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
import io.gs2.cdk.core.model.AcquireAction;
import io.gs2.cdk.globalCounter.model.options.CounterRewardOptions;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class CounterReward {
    private Long threshold;
    private Long minimumContribution;
    private List<AcquireAction> acquireActions = null;

    public CounterReward(
        Long threshold,
        Long minimumContribution,
        CounterRewardOptions options
    ) {
        this.threshold = threshold;
        this.minimumContribution = minimumContribution;
        this.acquireActions = options.acquireActions;
    }
    public CounterReward(
        Long threshold,
        Long minimumContribution
    ) {
        this.threshold = threshold;
        this.minimumContribution = minimumContribution;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.threshold != null) {
            properties.put("threshold", this.threshold);
        }
        if (this.acquireActions != null) {
            properties.put("acquireActions", this.acquireActions.stream().map(v -> v.properties(
                    )).collect(Collectors.toList()));
        }
        if (this.minimumContribution != null) {
            properties.put("minimumContribution", this.minimumContribution);
        }

        return properties;
    }
}
