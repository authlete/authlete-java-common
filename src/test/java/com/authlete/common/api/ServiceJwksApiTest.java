/*
 * Copyright (C) 2026 Authlete, Inc.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.authlete.common.api;


import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import com.authlete.common.conf.AuthleteSimpleConfiguration;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;


public class ServiceJwksApiTest
{
    private static final String SERVICE_ID   = "123";
    private static final String ACCESS_TOKEN = "service-access-token";
    private static final String PRIVATE_JWKS = "{\"keys\":[{\"kty\":\"oct\",\"kid\":\"k1\",\"k\":\"c2VjcmV0\"}]}";
    private static final String PUBLIC_JWKS  = "{\"keys\":[]}";


    private HttpServer server;
    private AuthleteApi api;

    private String requestMethod;
    private String requestPath;
    private String requestAuthorization;
    private String requestContentType;
    private String requestBody;


    @Before
    public void setUp() throws IOException
    {
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", this::handle);
        server.start();

        AuthleteSimpleConfiguration conf = new AuthleteSimpleConfiguration()
                .setApiVersion("V3")
                .setBaseUrl("http://127.0.0.1:" + server.getAddress().getPort())
                .setServiceApiKey(SERVICE_ID)
                .setServiceAccessToken(ACCESS_TOKEN);

        api = new AuthleteApiImplV3(conf);
    }


    @After
    public void tearDown()
    {
        server.stop(0);
    }


    private void handle(HttpExchange exchange) throws IOException
    {
        requestMethod        = exchange.getRequestMethod();
        requestPath          = exchange.getRequestURI().getPath();
        requestAuthorization = exchange.getRequestHeaders().getFirst("Authorization");
        requestContentType   = exchange.getRequestHeaders().getFirst("Content-Type");
        requestBody          = read(exchange.getRequestBody());

        if (!"DELETE".equals(requestMethod))
        {
            byte[] body = PUBLIC_JWKS.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, body.length);

            try (OutputStream out = exchange.getResponseBody())
            {
                out.write(body);
            }
        }
        else
        {
            exchange.sendResponseHeaders(204, -1);
        }

        exchange.close();
    }


    private static String read(InputStream in) throws IOException
    {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int length;

        while ((length = in.read(buffer)) != -1)
        {
            out.write(buffer, 0, length);
        }

        return new String(out.toByteArray(), StandardCharsets.UTF_8);
    }


    @Test
    public void updateServiceJwksSendsTheJwkSetAsIs()
    {
        String response = api.updateServiceJwks(PRIVATE_JWKS);

        assertEquals("PUT", requestMethod);
        assertEquals("/api/" + SERVICE_ID + "/jwks", requestPath);
        assertEquals("Bearer " + ACCESS_TOKEN, requestAuthorization);
        assertEquals("application/json", requestContentType);
        assertEquals(PRIVATE_JWKS, requestBody);
        assertEquals(PUBLIC_JWKS, response);
    }


    @Test
    public void deleteServiceJwksSendsDelete()
    {
        api.deleteServiceJwks();

        assertEquals("DELETE", requestMethod);
        assertEquals("/api/" + SERVICE_ID + "/jwks", requestPath);
        assertEquals("Bearer " + ACCESS_TOKEN, requestAuthorization);
        assertEquals("", requestBody);
        assertNull(requestContentType);
    }


    @Test
    public void federationJwksMethodsCallTheirOwnApi()
    {
        String path = "/api/" + SERVICE_ID + "/federation/jwks";

        assertEquals(PUBLIC_JWKS, api.getServiceFederationJwks());
        assertRequest("GET", path, "");

        assertEquals(PUBLIC_JWKS, api.updateServiceFederationJwks(PRIVATE_JWKS));
        assertRequest("PUT", path, PRIVATE_JWKS);

        api.deleteServiceFederationJwks();
        assertRequest("DELETE", path, "");
    }


    @Test
    public void credentialJwksMethodsCallTheirOwnApi()
    {
        String path = "/api/" + SERVICE_ID + "/credential/jwks";

        assertEquals(PUBLIC_JWKS, api.getServiceCredentialJwks());
        assertRequest("GET", path, "");

        assertEquals(PUBLIC_JWKS, api.updateServiceCredentialJwks(PRIVATE_JWKS));
        assertRequest("PUT", path, PRIVATE_JWKS);

        api.deleteServiceCredentialJwks();
        assertRequest("DELETE", path, "");
    }


    private void assertRequest(String method, String path, String body)
    {
        assertEquals(method, requestMethod);
        assertEquals(path, requestPath);
        assertEquals("Bearer " + ACCESS_TOKEN, requestAuthorization);
        assertEquals(body, requestBody);
    }
}
