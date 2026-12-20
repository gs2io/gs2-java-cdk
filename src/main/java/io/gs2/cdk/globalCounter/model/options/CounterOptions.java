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
package io.gs2.cdk.globalCounter.model.options;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class CounterOptions {
    public String targetId;
    public List<Long> seenShardValues;
    public Long aggregatedAt;
    public Long aggregatingUntil;
    public Long revision;
    
    public CounterOptions withTargetId(
        String targetId
    ) {
        this.targetId = targetId;
        return this;
    }
    
    public CounterOptions withSeenShardValues(
        List<Long> seenShardValues
    ) {
        this.seenShardValues = seenShardValues;
        return this;
    }
    
    public CounterOptions withAggregatedAt(
        Long aggregatedAt
    ) {
        this.aggregatedAt = aggregatedAt;
        return this;
    }
    
    public CounterOptions withAggregatingUntil(
        Long aggregatingUntil
    ) {
        this.aggregatingUntil = aggregatingUntil;
        return this;
    }
    
    public CounterOptions withRevision(
        Long revision
    ) {
        this.revision = revision;
        return this;
    }
}

