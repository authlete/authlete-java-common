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
package com.authlete.common.dto;


import java.io.Serializable;


/**
 * Workload Identity Provider.
 *
 * <p>
 * This class holds the information required for Workload Identity Provider
 * registration.
 * </p>
 *
 * <p>
 * The {@code identifier} property represents the issuer identifier of the
 * Workload Identity Provider. This property is mandatory, and its value
 * must be an HTTP-accessible URL with no query or fragment component.
 * </p>
 *
 * <p>
 * The {@code tenantClaimName} property represents the name of the claim
 * used to distinguish Workload Identity Providers when they share the same
 * issuer identifier. This property is optional.
 * </p>
 *
 * <p>
 * Because the current Authlete implementation does not support direct JWK
 * Set registration, this class does not include properties for that purpose.
 * Instead, Workload Identity Providers must include a {@code jwks_uri}
 * parameter in their metadata and publish their JWK Set documents at the
 * location indicated by that parameter.
 * </p>
 *
 * @since 4.54
 * @since Authlete 3.0.41
 */
public class WorkloadIdentityProvider implements Serializable
{
    private static final long serialVersionUID = 1L;


    /**
     * The issuer identifier of this Workload Identity Provider.
     */
    private String identifier;


    /**
     * The name of the claim used to distinguish Workload Identity Providers
     * when they share the same identifier.
     */
    private String tenantClaimName;


    /**
     * Get the issuer identifier of this Workload Identity Provider.
     *
     * @return
     *         The issuer identifier.
     */
    public String getIdentifier()
    {
        return identifier;
    }


    /**
     * Set the issuer identifier of this Workload Identity Provider.
     *
     * @param identifier
     *         The issuer identifier. It must be an HTTP-accessible URL with
     *         no query or fragment component.
     *
     * @return
     *         {@code this} object.
     */
    public WorkloadIdentityProvider setIdentifier(String identifier)
    {
        this.identifier = identifier;

        return this;
    }


    /**
     * Get the name of the claim used to distinguish Workload Identity
     * Providers when they share the same issuer identifier.
     *
     * <p>
     * In cases where each Workload Identity Provider has its own issuer
     * identifier, the identifier alone is sufficient to identify the provider.
     * However, when multiple Workload Identity Providers share the same issuer
     * identifier, an additional distinguishing attribute is required. Workload
     * Authorization Grant (WAG) assertions issued by such providers are expected
     * to contain a claim that differentiates them. This {@code tenantClaimName}
     * property specifies the name of that claim.
     * </p>
     *
     * <p>
     * If a non-empty value is set for this property, WAG assertions issued by
     * the Workload Identity Provider must contain the specified claim.
     * </p>
     *
     * @return
     *         The name of the claim for multi-tenancy. For example,
     *         {@code "tenant"}.
     */
    public String getTenantClaimName()
    {
        return tenantClaimName;
    }


    /**
     * Set the name of the claim used to distinguish Workload Identity
     * Providers when they share the same issuer identifier.
     *
     * <p>
     * In cases where each Workload Identity Provider has its own issuer
     * identifier, the identifier alone is sufficient to identify the provider.
     * However, when multiple Workload Identity Providers share the same issuer
     * identifier, an additional distinguishing attribute is required. Workload
     * Authorization Grant (WAG) assertions issued by such providers are expected
     * to contain a claim that differentiates them. This {@code tenantClaimName}
     * property specifies the name of that claim.
     * </p>
     *
     * <p>
     * If a non-empty value is set for this property, WAG assertions issued by
     * the Workload Identity Provider must contain the specified claim.
     * </p>
     *
     * @param tenantClaimName
     *         The name of the claim for multi-tenancy. For example,
     *         {@code "tenant"}.
     *
     * @return
     *         {@code this} object.
     */
    public WorkloadIdentityProvider setTenantClaimName(String tenantClaimName)
    {
        this.tenantClaimName = tenantClaimName;

        return this;
    }
}
