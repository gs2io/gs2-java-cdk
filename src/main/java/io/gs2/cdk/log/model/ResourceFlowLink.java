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
package io.gs2.cdk.log.model;
import io.gs2.cdk.log.model.options.ResourceFlowLinkOptions;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class ResourceFlowLink {
    private Integer source;
    private Integer target;
    private Double value;
    private Long units;
    private Double amount = null;

    public ResourceFlowLink(
        Integer source,
        Integer target,
        Double value,
        Long units,
        ResourceFlowLinkOptions options
    ) {
        this.source = source;
        this.target = target;
        this.value = value;
        this.units = units;
        this.amount = options.amount;
    }
    public ResourceFlowLink(
        Integer source,
        Integer target,
        Double value,
        Long units
    ) {
        this.source = source;
        this.target = target;
        this.value = value;
        this.units = units;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.source != null) {
            properties.put("source", this.source);
        }
        if (this.target != null) {
            properties.put("target", this.target);
        }
        if (this.value != null) {
            properties.put("value", this.value);
        }
        if (this.units != null) {
            properties.put("units", this.units);
        }
        if (this.amount != null) {
            properties.put("amount", this.amount);
        }

        return properties;
    }
}
