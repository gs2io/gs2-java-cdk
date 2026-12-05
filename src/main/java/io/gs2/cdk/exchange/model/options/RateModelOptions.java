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
package io.gs2.cdk.exchange.model.options;
import io.gs2.cdk.core.model.VerifyAction;
import io.gs2.cdk.core.model.ConsumeAction;
import io.gs2.cdk.core.model.AcquireAction;
import io.gs2.cdk.exchange.model.enums.RateModelTimingType;
import io.gs2.cdk.exchange.model.enums.RateModelCancelMode;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class RateModelOptions {
    public String metadata;
    public List<VerifyAction> verifyActions;
    public List<ConsumeAction> consumeActions;
    public Integer lockTime;
    public List<AcquireAction> acquireActions;
    public RateModelCancelMode cancelMode;
    public List<AcquireAction> cancelAcquireActions;
    
    public RateModelOptions withMetadata(
        String metadata
    ) {
        this.metadata = metadata;
        return this;
    }
    
    public RateModelOptions withVerifyActions(
        List<VerifyAction> verifyActions
    ) {
        this.verifyActions = verifyActions;
        return this;
    }
    
    public RateModelOptions withConsumeActions(
        List<ConsumeAction> consumeActions
    ) {
        this.consumeActions = consumeActions;
        return this;
    }
    
    public RateModelOptions withLockTime(
        Integer lockTime
    ) {
        this.lockTime = lockTime;
        return this;
    }
    
    public RateModelOptions withAcquireActions(
        List<AcquireAction> acquireActions
    ) {
        this.acquireActions = acquireActions;
        return this;
    }
    
    public RateModelOptions withCancelMode(
        RateModelCancelMode cancelMode
    ) {
        this.cancelMode = cancelMode;
        return this;
    }
    
    public RateModelOptions withCancelAcquireActions(
        List<AcquireAction> cancelAcquireActions
    ) {
        this.cancelAcquireActions = cancelAcquireActions;
        return this;
    }
}

