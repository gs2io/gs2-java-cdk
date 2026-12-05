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
package io.gs2.cdk.money2.stampSheet;

import io.gs2.cdk.core.model.AcquireAction;
import io.gs2.cdk.core.model.ConsumeAction;
import io.gs2.cdk.core.model.VerifyAction;
import io.gs2.cdk.money2.model.DepositTransaction;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class DepositByUserId extends AcquireAction {

    public DepositByUserId(
        String namespaceName,
        Integer slot,
        List<DepositTransaction> depositTransactions,
        Boolean ignoreBuff,
        String userId
    ) {
        super(
            "Gs2Money2:DepositByUserId",
            new HashMap<>() {
                {
                    put("namespaceName", namespaceName);
                    put("slot", slot);
                    put("depositTransactions", depositTransactions);
                    put("ignoreBuff", ignoreBuff);
                    put("userId", userId);
                }
            }
        );
    }
}
