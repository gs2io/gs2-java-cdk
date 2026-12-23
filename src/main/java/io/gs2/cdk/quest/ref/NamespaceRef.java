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
package io.gs2.cdk.quest.ref;

import io.gs2.cdk.core.func.GetAttr;
import io.gs2.cdk.core.func.Join;
import io.gs2.cdk.quest.ref.QuestGroupModelRef;
import io.gs2.cdk.quest.stampSheet.CreateProgressByUserId;
import io.gs2.cdk.core.model.Config;
import io.gs2.cdk.core.model.AcquireAction;
import io.gs2.cdk.quest.stampSheet.DeleteProgressByUserId;
import io.gs2.cdk.quest.stampSheet.VerifyCompletedQuestListByUserId;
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

    public QuestGroupModelRef questGroupModel(
        String questGroupName
    ) {
        return (new QuestGroupModelRef(
            this.namespaceName,
            questGroupName
        ));
    }

    public CreateProgressByUserId createProgress(
        String questModelId,
        Boolean force,
        List<Config> config,
        List<AcquireAction> revertAcquireActions,
        String userId
    ) {
        return (new CreateProgressByUserId(
            this.namespaceName,
            questModelId,
            force,
            config,
            revertAcquireActions,
            userId
        ));
    }


    public CreateProgressByUserId createProgress(
        String questModelId,
        Boolean force,
        List<Config> config,
        List<AcquireAction> revertAcquireActions
    ) {
        return (new CreateProgressByUserId(
            this.namespaceName,
            questModelId,
            force,
            config,
            revertAcquireActions,
            "#{userId}"
        ));
    }

    public DeleteProgressByUserId deleteProgress(
        String transactionId,
        String userId
    ) {
        return (new DeleteProgressByUserId(
            this.namespaceName,
            transactionId,
            userId
        ));
    }


    public DeleteProgressByUserId deleteProgress(
        String transactionId
    ) {
        return (new DeleteProgressByUserId(
            this.namespaceName,
            transactionId,
            "#{userId}"
        ));
    }

    public VerifyCompletedQuestListByUserId verifyCompletedQuestList(
        String questGroupName,
        String questName,
        String verifyType,
        String userId
    ) {
        return (new VerifyCompletedQuestListByUserId(
            this.namespaceName,
            questGroupName,
            questName,
            verifyType,
            userId
        ));
    }


    public VerifyCompletedQuestListByUserId verifyCompletedQuestList(
        String questGroupName,
        String questName,
        String verifyType
    ) {
        return (new VerifyCompletedQuestListByUserId(
            this.namespaceName,
            questGroupName,
            questName,
            verifyType,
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
                "quest",
                this.namespaceName
            )
        )).str(
        );
    }
}
