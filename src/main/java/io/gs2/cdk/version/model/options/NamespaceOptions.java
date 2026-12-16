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
package io.gs2.cdk.version.model.options;
import io.gs2.cdk.core.model.TransactionSetting;
import io.gs2.cdk.version.model.TransactionSettingV2;
import io.gs2.cdk.core.model.ScriptSetting;
import io.gs2.cdk.core.model.LogSetting;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class NamespaceOptions {
    public String description;
    @Deprecated
    public TransactionSetting transactionSetting;
    public TransactionSettingV2 transactionSettingV2;
    public Boolean enforceOnAllRequests;
    public String enforcementExemptSecurityPolicyId;
    public ScriptSetting acceptVersionScript;
    public String checkVersionTriggerScriptId;
    public LogSetting logSetting;
    
    public NamespaceOptions withDescription(
        String description
    ) {
        this.description = description;
        return this;
    }
    
    public NamespaceOptions withTransactionSetting(
        TransactionSetting transactionSetting
    ) {
        this.transactionSetting = transactionSetting;
        return this;
    }
    
    public NamespaceOptions withTransactionSettingV2(
        TransactionSettingV2 transactionSettingV2
    ) {
        this.transactionSettingV2 = transactionSettingV2;
        return this;
    }
    
    public NamespaceOptions withEnforceOnAllRequests(
        Boolean enforceOnAllRequests
    ) {
        this.enforceOnAllRequests = enforceOnAllRequests;
        return this;
    }
    
    public NamespaceOptions withEnforcementExemptSecurityPolicyId(
        String enforcementExemptSecurityPolicyId
    ) {
        this.enforcementExemptSecurityPolicyId = enforcementExemptSecurityPolicyId;
        return this;
    }
    
    public NamespaceOptions withAcceptVersionScript(
        ScriptSetting acceptVersionScript
    ) {
        this.acceptVersionScript = acceptVersionScript;
        return this;
    }
    
    public NamespaceOptions withCheckVersionTriggerScriptId(
        String checkVersionTriggerScriptId
    ) {
        this.checkVersionTriggerScriptId = checkVersionTriggerScriptId;
        return this;
    }
    
    public NamespaceOptions withLogSetting(
        LogSetting logSetting
    ) {
        this.logSetting = logSetting;
        return this;
    }
}

