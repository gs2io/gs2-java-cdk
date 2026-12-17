/*
 * Copyright 2016- Game Server Services, Inc. or its affiliates. All Rights
 * Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License").
 * You may not use this file except in compliance with the License.
 * A copy of the License is located at
 *
 *  http://www.apache.org/licenses/LICENSE-2.0
 *
 * or in the "license" file accompanying this file. This file is distributed
 * on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either
 * express or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */
package io.gs2.cdk.version.model;
import io.gs2.cdk.version.model.options.MaintenanceOptions;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class Maintenance {
    private String name;
    private Boolean stopsAllApis;
    private String metadata = null;
    private Long endAt = null;

    public Maintenance(
        String name,
        Boolean stopsAllApis,
        MaintenanceOptions options
    ) {
        this.name = name;
        this.stopsAllApis = stopsAllApis;
        this.metadata = options.metadata;
        this.endAt = options.endAt;
    }
    public Maintenance(
        String name,
        Boolean stopsAllApis
    ) {
        this.name = name;
        this.stopsAllApis = stopsAllApis;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.name != null) {
            properties.put("name", this.name);
        }
        if (this.metadata != null) {
            properties.put("metadata", this.metadata);
        }
        if (this.stopsAllApis != null) {
            properties.put("stopsAllApis", this.stopsAllApis);
        }
        if (this.endAt != null) {
            properties.put("endAt", this.endAt);
        }

        return properties;
    }
}
