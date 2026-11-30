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
package io.gs2.cdk.guild.model.options;
import io.gs2.cdk.core.model.TransactionSetting;
import io.gs2.cdk.guild.model.TransactionSettingV2;
import io.gs2.cdk.guild.model.MobileNotificationMessage;
import io.gs2.cdk.core.model.NotificationSetting;
import io.gs2.cdk.core.model.ScriptSetting;
import io.gs2.cdk.core.model.LogSetting;
import io.gs2.cdk.guild.model.enums.NamespaceEnableCollaborateChat;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class NamespaceEnableCollaborateChatIsDisableOptions {
    public String description;
    public TransactionSetting transactionSetting;
    public TransactionSettingV2 transactionSettingV2;
    public NotificationSetting changeNotification;
    public NotificationSetting joinNotification;
    public NotificationSetting leaveNotification;
    public NotificationSetting changeMemberNotification;
    public Boolean changeMemberNotificationIgnoreChangeMetadata;
    public NotificationSetting receiveRequestNotification;
    public NotificationSetting removeRequestNotification;
    public ScriptSetting createGuildScript;
    public ScriptSetting updateGuildScript;
    public ScriptSetting joinGuildScript;
    public ScriptSetting receiveJoinRequestScript;
    public ScriptSetting leaveGuildScript;
    public ScriptSetting changeRoleScript;
    public ScriptSetting deleteGuildScript;
    public LogSetting logSetting;
    public Long revision;
    
    public NamespaceEnableCollaborateChatIsDisableOptions withDescription(
        String description
    ) {
        this.description = description;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withTransactionSetting(
        TransactionSetting transactionSetting
    ) {
        this.transactionSetting = transactionSetting;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withTransactionSettingV2(
        TransactionSettingV2 transactionSettingV2
    ) {
        this.transactionSettingV2 = transactionSettingV2;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withChangeNotification(
        NotificationSetting changeNotification
    ) {
        this.changeNotification = changeNotification;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withJoinNotification(
        NotificationSetting joinNotification
    ) {
        this.joinNotification = joinNotification;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withLeaveNotification(
        NotificationSetting leaveNotification
    ) {
        this.leaveNotification = leaveNotification;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withChangeMemberNotification(
        NotificationSetting changeMemberNotification
    ) {
        this.changeMemberNotification = changeMemberNotification;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withChangeMemberNotificationIgnoreChangeMetadata(
        Boolean changeMemberNotificationIgnoreChangeMetadata
    ) {
        this.changeMemberNotificationIgnoreChangeMetadata = changeMemberNotificationIgnoreChangeMetadata;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withReceiveRequestNotification(
        NotificationSetting receiveRequestNotification
    ) {
        this.receiveRequestNotification = receiveRequestNotification;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withRemoveRequestNotification(
        NotificationSetting removeRequestNotification
    ) {
        this.removeRequestNotification = removeRequestNotification;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withCreateGuildScript(
        ScriptSetting createGuildScript
    ) {
        this.createGuildScript = createGuildScript;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withUpdateGuildScript(
        ScriptSetting updateGuildScript
    ) {
        this.updateGuildScript = updateGuildScript;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withJoinGuildScript(
        ScriptSetting joinGuildScript
    ) {
        this.joinGuildScript = joinGuildScript;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withReceiveJoinRequestScript(
        ScriptSetting receiveJoinRequestScript
    ) {
        this.receiveJoinRequestScript = receiveJoinRequestScript;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withLeaveGuildScript(
        ScriptSetting leaveGuildScript
    ) {
        this.leaveGuildScript = leaveGuildScript;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withChangeRoleScript(
        ScriptSetting changeRoleScript
    ) {
        this.changeRoleScript = changeRoleScript;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withDeleteGuildScript(
        ScriptSetting deleteGuildScript
    ) {
        this.deleteGuildScript = deleteGuildScript;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withLogSetting(
        LogSetting logSetting
    ) {
        this.logSetting = logSetting;
        return this;
    }
    
    public NamespaceEnableCollaborateChatIsDisableOptions withRevision(
        Long revision
    ) {
        this.revision = revision;
        return this;
    }
}
