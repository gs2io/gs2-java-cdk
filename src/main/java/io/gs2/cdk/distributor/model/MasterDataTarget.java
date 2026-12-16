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
package io.gs2.cdk.distributor.model;
import io.gs2.cdk.distributor.model.options.MasterDataTargetOptions;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class MasterDataTarget {
    private String service;
    private String namespaceName;

    public MasterDataTarget(
        String service,
        String namespaceName,
        MasterDataTargetOptions options
    ) {
        this.service = service;
        this.namespaceName = namespaceName;
    }
    public MasterDataTarget(
        String service,
        String namespaceName
    ) {
        this.service = service;
        this.namespaceName = namespaceName;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.service != null) {
            properties.put("service", this.service);
        }
        if (this.namespaceName != null) {
            properties.put("namespaceName", this.namespaceName);
        }

        return properties;
    }
}
