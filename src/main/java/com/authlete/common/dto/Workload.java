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
 * Workload information.
 *
 * <p>
 * This class represents information about the workload associated with an
 * access token issued by Workload Authorization Grant (WAG).
 * </p>
 *
 * @since 4.54
 * @since Authlete 3.0.41
 */
public class Workload implements Serializable
{
    private static final long serialVersionUID = 1L;


    /**
     * The issuer identifier of the Workload Identity Provider.
     */
    private String provider;


    /**
     * The tenant identifier.
     */
    private String tenant;


    /**
     * The workload identifier.
     */
    private String identifier;


    /**
     * The nickname of the workload.
     */
    private String nickname;


    /**
     * Get the issuer identifier of the Workload Identity Provider.
     *
     * <p>
     * This corresponds to the {@code iss} claim in the Workload Authorization
     * Grant (WAG) assertion.
     * </p>
     *
     * @return
     *         The issuer identifier of the Workload Identity Provider.
     */
    public String getProvider()
    {
        return provider;
    }


    /**
     * Set the issuer identifier of the Workload Identity Provider.
     *
     * <p>
     * This corresponds to the {@code iss} claim in the Workload Authorization
     * Grant (WAG) assertion.
     * </p>
     *
     * @param provider
     *         The issuer identifier of the Workload Identity Provider.
     *
     * @return
     *         {@code this} object.
     */
    public Workload setProvider(String provider)
    {
        this.provider = provider;

        return this;
    }


    /**
     * Get the tenant identifier.
     *
     * <p>
     * If the Workload Identity Provider registration specifies a claim name
     * to distinguish providers sharing the same issuer identifier, the claim
     * must be included in the Workload Authorization Grant (WAG) assertion.
     * This property corresponds to the claim.
     * </p>
     *
     * @return
     *         The tenant identifier.
     */
    public String getTenant()
    {
        return tenant;
    }


    /**
     * Set the tenant identifier.
     *
     * <p>
     * If the Workload Identity Provider registration specifies a claim name
     * to distinguish providers sharing the same issuer identifier, the claim
     * must be included in the Workload Authorization Grant (WAG) assertion.
     * This property corresponds to the claim.
     * </p>
     *
     * @param tenant
     *         The tenant identifier.
     *
     * @return
     *         {@code this} object.
     */
    public Workload setTenant(String tenant)
    {
        this.tenant = tenant;

        return this;
    }


    /**
     * Get the workload identifier (also known as the agent identifier in the
     * context of Workload Authorization Grant).
     *
     * <p>
     * This corresponds to the {@code sub} claim in the Workload Authorization
     * Grant (WAG) assertion.
     * </p>
     *
     * @return
     *         The workload identifier.
     */
    public String getIdentifier()
    {
        return identifier;
    }


    /**
     * Set the workload identifier (also known as the agent identifier in the
     * context of Workload Authorization Grant).
     *
     * <p>
     * This corresponds to the {@code sub} claim in the Workload Authorization
     * Grant (WAG) assertion.
     * </p>
     *
     * @param identifier
     *         The workload identifier.
     *
     * @return
     *         {@code this} object.
     */
    public Workload setIdentifier(String identifier)
    {
        this.identifier = identifier;

        return this;
    }


    /**
     * Get the human-readable nickname of the workload.
     *
     * <p>
     * This corresponds to the {@code nickname} claim in the Workload Authorization
     * Grant (WAG) assertion.
     * </p>
     *
     * @return
     *         The nickname of the workload.
     */
    public String getNickname()
    {
        return nickname;
    }


    /**
     * Set the human-readable nickname of the workload.
     *
     * <p>
     * This corresponds to the {@code nickname} claim in the Workload Authorization
     * Grant (WAG) assertion.
     * </p>
     *
     * @param nickname
     *         The nickname of the workload.
     *
     * @return
     *         {@code this} object.
     */
    public Workload setNickname(String nickname)
    {
        this.nickname = nickname;

        return this;
    }
}
