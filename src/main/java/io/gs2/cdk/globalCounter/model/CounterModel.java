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
import io.gs2.cdk.globalCounter.model.CounterReward;
import io.gs2.cdk.globalCounter.model.options.CounterModelOptions;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class CounterModel {
    private String name;
    private Integer minimumShardCount;
    private String metadata = null;
    private Long perUserLimit = null;
    private String scheduleEventId = null;
    private List<CounterReward> rewards = null;

    public CounterModel(
        String name,
        Integer minimumShardCount,
        CounterModelOptions options
    ) {
        this.name = name;
        this.minimumShardCount = minimumShardCount;
        this.metadata = options.metadata;
        this.perUserLimit = options.perUserLimit;
        this.scheduleEventId = options.scheduleEventId;
        this.rewards = options.rewards;
    }
    public CounterModel(
        String name,
        Integer minimumShardCount
    ) {
        this.name = name;
        this.minimumShardCount = minimumShardCount;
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
        if (this.perUserLimit != null) {
            properties.put("perUserLimit", this.perUserLimit);
        }
        if (this.scheduleEventId != null) {
            properties.put("scheduleEventId", this.scheduleEventId);
        }
        if (this.minimumShardCount != null) {
            properties.put("minimumShardCount", this.minimumShardCount);
        }
        if (this.rewards != null) {
            properties.put("rewards", this.rewards.stream().map(v -> v.properties(
                    )).collect(Collectors.toList()));
        }

        return properties;
    }
}
