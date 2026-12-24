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
package io.gs2.cdk.money2.model.options;
import io.gs2.cdk.core.model.TransactionSetting;
import io.gs2.cdk.money2.model.TransactionSettingV2;
import io.gs2.cdk.money2.model.PlatformSetting;
import io.gs2.cdk.core.model.ScriptSetting;
import io.gs2.cdk.core.model.NotificationSetting;
import io.gs2.cdk.core.model.LogSetting;
import io.gs2.cdk.money2.model.enums.NamespaceCurrencyUsagePriority;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class NamespaceOptions {
    public String description;
    @Deprecated
    public TransactionSetting transactionSetting;
    public TransactionSettingV2 transactionSettingV2;
    public ScriptSetting depositBalanceScript;
    public ScriptSetting withdrawBalanceScript;
    public ScriptSetting verifyReceiptScript;
    public String subscribeScript;
    public String renewScript;
    public String unsubscribeScript;
    public ScriptSetting takeOverScript;
    public String refundScript;
    public NotificationSetting changeSubscriptionStatusNotification;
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
    
    public NamespaceOptions withDepositBalanceScript(
        ScriptSetting depositBalanceScript
    ) {
        this.depositBalanceScript = depositBalanceScript;
        return this;
    }
    
    public NamespaceOptions withWithdrawBalanceScript(
        ScriptSetting withdrawBalanceScript
    ) {
        this.withdrawBalanceScript = withdrawBalanceScript;
        return this;
    }
    
    public NamespaceOptions withVerifyReceiptScript(
        ScriptSetting verifyReceiptScript
    ) {
        this.verifyReceiptScript = verifyReceiptScript;
        return this;
    }
    
    public NamespaceOptions withSubscribeScript(
        String subscribeScript
    ) {
        this.subscribeScript = subscribeScript;
        return this;
    }
    
    public NamespaceOptions withRenewScript(
        String renewScript
    ) {
        this.renewScript = renewScript;
        return this;
    }
    
    public NamespaceOptions withUnsubscribeScript(
        String unsubscribeScript
    ) {
        this.unsubscribeScript = unsubscribeScript;
        return this;
    }
    
    public NamespaceOptions withTakeOverScript(
        ScriptSetting takeOverScript
    ) {
        this.takeOverScript = takeOverScript;
        return this;
    }
    
    public NamespaceOptions withRefundScript(
        String refundScript
    ) {
        this.refundScript = refundScript;
        return this;
    }
    
    public NamespaceOptions withChangeSubscriptionStatusNotification(
        NotificationSetting changeSubscriptionStatusNotification
    ) {
        this.changeSubscriptionStatusNotification = changeSubscriptionStatusNotification;
        return this;
    }
    
    public NamespaceOptions withLogSetting(
        LogSetting logSetting
    ) {
        this.logSetting = logSetting;
        return this;
    }
}

