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
package io.gs2.cdk.account.model.options;
import io.gs2.cdk.core.model.TransactionSetting;
import io.gs2.cdk.account.model.TransactionSettingV2;
import io.gs2.cdk.core.model.ScriptSetting;
import io.gs2.cdk.account.model.AccountDeletionSetting;
import io.gs2.cdk.account.model.RevocationSetting;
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
    public Boolean changePasswordIfTakeOver;
    public Boolean differentUserIdForLoginAndDataRetention;
    public ScriptSetting createAccountScript;
    public ScriptSetting authenticationScript;
    public ScriptSetting createTakeOverScript;
    public ScriptSetting doTakeOverScript;
    public ScriptSetting banScript;
    public ScriptSetting unBanScript;
    public AccountDeletionSetting accountDeletionSetting;
    public ScriptSetting requestDeletionScript;
    public ScriptSetting cancelDeletionScript;
    public ScriptSetting executeDeletionScript;
    public RevocationSetting revocationSetting;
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
    
    public NamespaceOptions withChangePasswordIfTakeOver(
        Boolean changePasswordIfTakeOver
    ) {
        this.changePasswordIfTakeOver = changePasswordIfTakeOver;
        return this;
    }
    
    public NamespaceOptions withDifferentUserIdForLoginAndDataRetention(
        Boolean differentUserIdForLoginAndDataRetention
    ) {
        this.differentUserIdForLoginAndDataRetention = differentUserIdForLoginAndDataRetention;
        return this;
    }
    
    public NamespaceOptions withCreateAccountScript(
        ScriptSetting createAccountScript
    ) {
        this.createAccountScript = createAccountScript;
        return this;
    }
    
    public NamespaceOptions withAuthenticationScript(
        ScriptSetting authenticationScript
    ) {
        this.authenticationScript = authenticationScript;
        return this;
    }
    
    public NamespaceOptions withCreateTakeOverScript(
        ScriptSetting createTakeOverScript
    ) {
        this.createTakeOverScript = createTakeOverScript;
        return this;
    }
    
    public NamespaceOptions withDoTakeOverScript(
        ScriptSetting doTakeOverScript
    ) {
        this.doTakeOverScript = doTakeOverScript;
        return this;
    }
    
    public NamespaceOptions withBanScript(
        ScriptSetting banScript
    ) {
        this.banScript = banScript;
        return this;
    }
    
    public NamespaceOptions withUnBanScript(
        ScriptSetting unBanScript
    ) {
        this.unBanScript = unBanScript;
        return this;
    }
    
    public NamespaceOptions withAccountDeletionSetting(
        AccountDeletionSetting accountDeletionSetting
    ) {
        this.accountDeletionSetting = accountDeletionSetting;
        return this;
    }
    
    public NamespaceOptions withRequestDeletionScript(
        ScriptSetting requestDeletionScript
    ) {
        this.requestDeletionScript = requestDeletionScript;
        return this;
    }
    
    public NamespaceOptions withCancelDeletionScript(
        ScriptSetting cancelDeletionScript
    ) {
        this.cancelDeletionScript = cancelDeletionScript;
        return this;
    }
    
    public NamespaceOptions withExecuteDeletionScript(
        ScriptSetting executeDeletionScript
    ) {
        this.executeDeletionScript = executeDeletionScript;
        return this;
    }
    
    public NamespaceOptions withRevocationSetting(
        RevocationSetting revocationSetting
    ) {
        this.revocationSetting = revocationSetting;
        return this;
    }
    
    public NamespaceOptions withLogSetting(
        LogSetting logSetting
    ) {
        this.logSetting = logSetting;
        return this;
    }
}

