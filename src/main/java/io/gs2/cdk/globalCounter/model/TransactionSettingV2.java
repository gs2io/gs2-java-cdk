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
package io.gs2.cdk.globalCounter.model;
import io.gs2.cdk.globalCounter.model.options.TransactionSettingV2Options;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class TransactionSettingV2 {
    private String distributorNamespaceId;
    private Boolean enableParallelExecution;

    public TransactionSettingV2(
        String distributorNamespaceId,
        Boolean enableParallelExecution,
        TransactionSettingV2Options options
    ) {
        this.distributorNamespaceId = distributorNamespaceId;
        this.enableParallelExecution = enableParallelExecution;
    }
    public TransactionSettingV2(
        String distributorNamespaceId,
        Boolean enableParallelExecution
    ) {
        this.distributorNamespaceId = distributorNamespaceId;
        this.enableParallelExecution = enableParallelExecution;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.distributorNamespaceId != null) {
            properties.put("distributorNamespaceId", this.distributorNamespaceId);
        }
        if (this.enableParallelExecution != null) {
            properties.put("enableParallelExecution", this.enableParallelExecution);
        }

        return properties;
    }
}
