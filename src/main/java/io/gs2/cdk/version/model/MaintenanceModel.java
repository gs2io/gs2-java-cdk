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
import io.gs2.cdk.version.model.options.MaintenanceModelOptions;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class MaintenanceModel {
    private String name;
    private String scheduleEventId;
    private String metadata = null;
    private String denySecurityPolicyId = null;
    private List<String> allowUserIds = null;

    public MaintenanceModel(
        String name,
        String scheduleEventId,
        MaintenanceModelOptions options
    ) {
        this.name = name;
        this.scheduleEventId = scheduleEventId;
        this.metadata = options.metadata;
        this.denySecurityPolicyId = options.denySecurityPolicyId;
        this.allowUserIds = options.allowUserIds;
    }
    public MaintenanceModel(
        String name,
        String scheduleEventId
    ) {
        this.name = name;
        this.scheduleEventId = scheduleEventId;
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
        if (this.scheduleEventId != null) {
            properties.put("scheduleEventId", this.scheduleEventId);
        }
        if (this.denySecurityPolicyId != null) {
            properties.put("denySecurityPolicyId", this.denySecurityPolicyId);
        }
        if (this.allowUserIds != null) {
            properties.put("allowUserIds", this.allowUserIds);
        }

        return properties;
    }
}
