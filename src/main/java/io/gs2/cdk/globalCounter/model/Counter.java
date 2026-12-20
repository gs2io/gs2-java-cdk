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
import io.gs2.cdk.globalCounter.model.options.CounterOptions;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class Counter {
    private String counterName;
    private Long season;
    private Long value;
    private Integer shardCount;
    private Integer maxShardCount;
    private Double writeRate;
    private String targetId = null;
    private List<Long> seenShardValues = null;
    private Long aggregatedAt = null;
    private Long aggregatingUntil = null;
    private Long revision = null;

    public Counter(
        String counterName,
        Long season,
        Long value,
        Integer shardCount,
        Integer maxShardCount,
        Double writeRate,
        CounterOptions options
    ) {
        this.counterName = counterName;
        this.season = season;
        this.value = value;
        this.shardCount = shardCount;
        this.maxShardCount = maxShardCount;
        this.writeRate = writeRate;
        this.targetId = options.targetId;
        this.seenShardValues = options.seenShardValues;
        this.aggregatedAt = options.aggregatedAt;
        this.aggregatingUntil = options.aggregatingUntil;
        this.revision = options.revision;
    }
    public Counter(
        String counterName,
        Long season,
        Long value,
        Integer shardCount,
        Integer maxShardCount,
        Double writeRate
    ) {
        this.counterName = counterName;
        this.season = season;
        this.value = value;
        this.shardCount = shardCount;
        this.maxShardCount = maxShardCount;
        this.writeRate = writeRate;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.counterName != null) {
            properties.put("counterName", this.counterName);
        }
        if (this.targetId != null) {
            properties.put("targetId", this.targetId);
        }
        if (this.season != null) {
            properties.put("season", this.season);
        }
        if (this.value != null) {
            properties.put("value", this.value);
        }
        if (this.shardCount != null) {
            properties.put("shardCount", this.shardCount);
        }
        if (this.maxShardCount != null) {
            properties.put("maxShardCount", this.maxShardCount);
        }
        if (this.seenShardValues != null) {
            properties.put("seenShardValues", this.seenShardValues);
        }
        if (this.writeRate != null) {
            properties.put("writeRate", this.writeRate);
        }
        if (this.aggregatedAt != null) {
            properties.put("aggregatedAt", this.aggregatedAt);
        }
        if (this.aggregatingUntil != null) {
            properties.put("aggregatingUntil", this.aggregatingUntil);
        }

        return properties;
    }
}
