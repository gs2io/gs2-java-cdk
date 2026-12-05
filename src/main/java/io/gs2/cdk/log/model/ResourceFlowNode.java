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
import io.gs2.cdk.log.model.options.ResourceFlowNodeOptions;
import io.gs2.cdk.log.model.enums.ResourceFlowNodeKind;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class ResourceFlowNode {
    private Integer column;
    private ResourceFlowNodeKind kind;
    private String key = null;

    public ResourceFlowNode(
        Integer column,
        ResourceFlowNodeKind kind,
        ResourceFlowNodeOptions options
    ) {
        this.column = column;
        this.kind = kind;
        this.key = options.key;
    }
    public ResourceFlowNode(
        Integer column,
        ResourceFlowNodeKind kind
    ) {
        this.column = column;
        this.kind = kind;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.column != null) {
            properties.put("column", this.column);
        }
        if (this.kind != null) {
            properties.put("kind", this.kind.toString(
            ));
        }
        if (this.key != null) {
            properties.put("key", this.key);
        }

        return properties;
    }
}
