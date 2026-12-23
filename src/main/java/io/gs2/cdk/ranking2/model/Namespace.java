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
package io.gs2.cdk.ranking2.model;

import io.gs2.cdk.core.model.CdkResource;
import io.gs2.cdk.core.model.Stack;
import io.gs2.cdk.core.func.GetAttr;
import io.gs2.cdk.core.model.TransactionSetting;
import io.gs2.cdk.ranking2.model.TransactionSettingV2;
import io.gs2.cdk.core.model.ScriptSetting;
import io.gs2.cdk.core.model.LogSetting;

import io.gs2.cdk.ranking2.ref.NamespaceRef;
import io.gs2.cdk.ranking2.model.CurrentMasterData;
import io.gs2.cdk.ranking2.model.GlobalRankingModel;
import io.gs2.cdk.ranking2.model.ClusterRankingModel;
import io.gs2.cdk.ranking2.model.SubscribeRankingModel;

import io.gs2.cdk.ranking2.model.options.NamespaceOptions;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class Namespace extends CdkResource {
    private Stack stack;
    private String name;
    private String description = null;
    @Deprecated
    private TransactionSetting transactionSetting = null;
    private TransactionSettingV2 transactionSettingV2 = null;
    private ScriptSetting putGlobalRankingScoreScript = null;
    private ScriptSetting putClusterRankingScoreScript = null;
    private ScriptSetting putSubscribeRankingScoreScript = null;
    private LogSetting logSetting = null;

    public Namespace(
        Stack stack,
        String name,
        NamespaceOptions options
    ) {
        super(
            "Ranking2_Namespace_" + name
        );

        this.stack = stack;
        this.name = name;
        this.description = options.description;
        this.transactionSetting = options.transactionSetting;
        this.transactionSettingV2 = options.transactionSettingV2;
        this.putGlobalRankingScoreScript = options.putGlobalRankingScoreScript;
        this.putClusterRankingScoreScript = options.putClusterRankingScoreScript;
        this.putSubscribeRankingScoreScript = options.putSubscribeRankingScoreScript;
        this.logSetting = options.logSetting;
        stack.addResource(
            this
        );
    }

    public Namespace(
        Stack stack,
        String name
    ) {
        super(
            "Ranking2_Namespace_" + name
        );

        this.stack = stack;
        this.name = name;
        stack.addResource(
            this
        );
    }


    public String alternateKeys(
    ) {
        return "name";
    }

    public String resourceType(
    ) {
        return "GS2::Ranking2::Namespace";
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.name != null) {
            properties.put("Name", this.name);
        }
        if (this.description != null) {
            properties.put("Description", this.description);
        }
        if (this.transactionSetting != null) {
            properties.put("TransactionSetting", this.transactionSetting.properties(
            ));
        }
        if (this.transactionSettingV2 != null) {
            properties.put("TransactionSettingV2", this.transactionSettingV2.properties(
            ));
        }
        if (this.putGlobalRankingScoreScript != null) {
            properties.put("PutGlobalRankingScoreScript", this.putGlobalRankingScoreScript.properties(
            ));
        }
        if (this.putClusterRankingScoreScript != null) {
            properties.put("PutClusterRankingScoreScript", this.putClusterRankingScoreScript.properties(
            ));
        }
        if (this.putSubscribeRankingScoreScript != null) {
            properties.put("PutSubscribeRankingScoreScript", this.putSubscribeRankingScoreScript.properties(
            ));
        }
        if (this.logSetting != null) {
            properties.put("LogSetting", this.logSetting.properties(
            ));
        }

        return properties;
    }

    public NamespaceRef ref(
    ) {
        return (new NamespaceRef(
            this.name
        ));
    }

    public GetAttr getAttrNamespaceId(
    ) {
        return (new GetAttr(
            this,
            "Item.NamespaceId",
            null
        ));
    }

    public Namespace masterData(
        List<GlobalRankingModel> globalRankingModels,
        List<ClusterRankingModel> clusterRankingModels,
        List<SubscribeRankingModel> subscribeRankingModels
    ) {
        (new CurrentMasterData(
            this.stack,
            this.name,
            globalRankingModels,
            clusterRankingModels,
            subscribeRankingModels
        )).addDependsOn(
            this
        );
        return this;
    }
}
