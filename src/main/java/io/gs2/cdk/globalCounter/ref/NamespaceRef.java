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
package io.gs2.cdk.globalCounter.ref;

import io.gs2.cdk.core.func.GetAttr;
import io.gs2.cdk.core.func.Join;
import io.gs2.cdk.globalCounter.ref.CounterModelRef;
import io.gs2.cdk.globalCounter.ref.CounterRef;
import io.gs2.cdk.globalCounter.stampSheet.IncreaseByUserId;
import io.gs2.cdk.globalCounter.stampSheet.CountUpByUserId;
import io.gs2.cdk.globalCounter.stampSheet.DecreaseByUserId;
import io.gs2.cdk.globalCounter.stampSheet.MarkReceivedByUserId;
import io.gs2.cdk.globalCounter.stampSheet.VerifyCounterValueByUserId;
import io.gs2.cdk.globalCounter.stampSheet.VerifyContributionByUserId;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class NamespaceRef {
    private String namespaceName;

    public NamespaceRef(
        String namespaceName
    ) {
        this.namespaceName = namespaceName;
    }

    public CounterModelRef counterModel(
        String counterName
    ) {
        return (new CounterModelRef(
            this.namespaceName,
            counterName
        ));
    }

    public IncreaseByUserId increase(
        String counterName,
        Long value,
        String targetId,
        String userId
    ) {
        return (new IncreaseByUserId(
            this.namespaceName,
            counterName,
            value,
            targetId,
            userId
        ));
    }


    public IncreaseByUserId increase(
        String counterName,
        Long value,
        String targetId
    ) {
        return (new IncreaseByUserId(
            this.namespaceName,
            counterName,
            value,
            targetId,
            "#{userId}"
        ));
    }

    public CountUpByUserId countUp(
        String counterName,
        String targetId,
        Long countUpValue,
        String userId
    ) {
        return (new CountUpByUserId(
            this.namespaceName,
            counterName,
            targetId,
            countUpValue,
            userId
        ));
    }


    public CountUpByUserId countUp(
        String counterName,
        String targetId,
        Long countUpValue
    ) {
        return (new CountUpByUserId(
            this.namespaceName,
            counterName,
            targetId,
            countUpValue,
            "#{userId}"
        ));
    }

    public DecreaseByUserId decrease(
        String counterName,
        Long value,
        String targetId,
        String userId
    ) {
        return (new DecreaseByUserId(
            this.namespaceName,
            counterName,
            value,
            targetId,
            userId
        ));
    }


    public DecreaseByUserId decrease(
        String counterName,
        Long value,
        String targetId
    ) {
        return (new DecreaseByUserId(
            this.namespaceName,
            counterName,
            value,
            targetId,
            "#{userId}"
        ));
    }

    public MarkReceivedByUserId markReceived(
        String counterName,
        Long threshold,
        String targetId,
        Long season,
        String userId
    ) {
        return (new MarkReceivedByUserId(
            this.namespaceName,
            counterName,
            threshold,
            targetId,
            season,
            userId
        ));
    }


    public MarkReceivedByUserId markReceived(
        String counterName,
        Long threshold,
        String targetId,
        Long season
    ) {
        return (new MarkReceivedByUserId(
            this.namespaceName,
            counterName,
            threshold,
            targetId,
            season,
            "#{userId}"
        ));
    }

    public VerifyCounterValueByUserId verifyCounterValue(
        String counterName,
        String verifyType,
        String targetId,
        Long value,
        Boolean multiplyValueSpecifyingQuantity,
        String userId
    ) {
        return (new VerifyCounterValueByUserId(
            this.namespaceName,
            counterName,
            verifyType,
            targetId,
            value,
            multiplyValueSpecifyingQuantity,
            userId
        ));
    }


    public VerifyCounterValueByUserId verifyCounterValue(
        String counterName,
        String verifyType,
        String targetId,
        Long value,
        Boolean multiplyValueSpecifyingQuantity
    ) {
        return (new VerifyCounterValueByUserId(
            this.namespaceName,
            counterName,
            verifyType,
            targetId,
            value,
            multiplyValueSpecifyingQuantity,
            "#{userId}"
        ));
    }

    public VerifyContributionByUserId verifyContribution(
        String counterName,
        String verifyType,
        String targetId,
        Long value,
        Boolean multiplyValueSpecifyingQuantity,
        String userId
    ) {
        return (new VerifyContributionByUserId(
            this.namespaceName,
            counterName,
            verifyType,
            targetId,
            value,
            multiplyValueSpecifyingQuantity,
            userId
        ));
    }


    public VerifyContributionByUserId verifyContribution(
        String counterName,
        String verifyType,
        String targetId,
        Long value,
        Boolean multiplyValueSpecifyingQuantity
    ) {
        return (new VerifyContributionByUserId(
            this.namespaceName,
            counterName,
            verifyType,
            targetId,
            value,
            multiplyValueSpecifyingQuantity,
            "#{userId}"
        ));
    }

    public String grn(
    ) {
        return (new Join(
            ":",
            Arrays.asList(
                "grn",
                "gs2",
                GetAttr.region(
                ).str(
                ),
                GetAttr.ownerId(
                ).str(
                ),
                "globalCounter",
                this.namespaceName
            )
        )).str(
        );
    }
}
