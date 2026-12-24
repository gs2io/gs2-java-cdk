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
package io.gs2.cdk.skillTree.ref;

import io.gs2.cdk.core.func.GetAttr;
import io.gs2.cdk.core.func.Join;
import io.gs2.cdk.skillTree.ref.NodeModelRef;
import io.gs2.cdk.skillTree.stampSheet.MarkReleaseByUserId;
import io.gs2.cdk.core.model.AcquireAction;
import io.gs2.cdk.skillTree.stampSheet.MarkResetByUserId;
import io.gs2.cdk.skillTree.stampSheet.VerifyStatusByUserId;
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

    public NodeModelRef nodeModel(
        String nodeModelName
    ) {
        return (new NodeModelRef(
            this.namespaceName,
            nodeModelName
        ));
    }

    public MarkReleaseByUserId markRelease(
        String propertyId,
        List<String> nodeModelNames,
        List<AcquireAction> revertAcquireActions,
        String userId
    ) {
        return (new MarkReleaseByUserId(
            this.namespaceName,
            propertyId,
            nodeModelNames,
            revertAcquireActions,
            userId
        ));
    }


    public MarkReleaseByUserId markRelease(
        String propertyId,
        List<String> nodeModelNames,
        List<AcquireAction> revertAcquireActions
    ) {
        return (new MarkReleaseByUserId(
            this.namespaceName,
            propertyId,
            nodeModelNames,
            revertAcquireActions,
            "#{userId}"
        ));
    }

    public MarkResetByUserId markReset(
        String propertyId,
        Long expectedRevision,
        String userId
    ) {
        return (new MarkResetByUserId(
            this.namespaceName,
            propertyId,
            expectedRevision,
            userId
        ));
    }


    public MarkResetByUserId markReset(
        String propertyId,
        Long expectedRevision
    ) {
        return (new MarkResetByUserId(
            this.namespaceName,
            propertyId,
            expectedRevision,
            "#{userId}"
        ));
    }

    public VerifyStatusByUserId verifyStatus(
        String propertyId,
        String nodeModelName,
        String verifyType,
        String userId
    ) {
        return (new VerifyStatusByUserId(
            this.namespaceName,
            propertyId,
            nodeModelName,
            verifyType,
            userId
        ));
    }


    public VerifyStatusByUserId verifyStatus(
        String propertyId,
        String nodeModelName,
        String verifyType
    ) {
        return (new VerifyStatusByUserId(
            this.namespaceName,
            propertyId,
            nodeModelName,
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
                "skillTree",
                this.namespaceName
            )
        )).str(
        );
    }
}
