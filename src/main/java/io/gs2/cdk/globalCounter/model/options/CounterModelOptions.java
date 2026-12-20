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
import io.gs2.cdk.core.model.AcquireAction;
import io.gs2.cdk.globalCounter.model.CounterReward;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class CounterModelOptions {
    public String metadata;
    public Long perUserLimit;
    public String scheduleEventId;
    public List<CounterReward> rewards;
    
    public CounterModelOptions withMetadata(
        String metadata
    ) {
        this.metadata = metadata;
        return this;
    }
    
    public CounterModelOptions withPerUserLimit(
        Long perUserLimit
    ) {
        this.perUserLimit = perUserLimit;
        return this;
    }
    
    public CounterModelOptions withScheduleEventId(
        String scheduleEventId
    ) {
        this.scheduleEventId = scheduleEventId;
        return this;
    }
    
    public CounterModelOptions withRewards(
        List<CounterReward> rewards
    ) {
        this.rewards = rewards;
        return this;
    }
}

