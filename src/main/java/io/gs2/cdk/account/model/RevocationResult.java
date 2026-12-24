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
package io.gs2.cdk.account.model;
import io.gs2.cdk.account.model.options.RevocationResultOptions;
import io.gs2.cdk.account.model.enums.RevocationResultTrigger;
import io.gs2.cdk.account.model.enums.RevocationResultStatus;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class RevocationResult {
    private String scheduleKey;
    private String userId;
    private Integer type;
    private RevocationResultTrigger trigger;
    private RevocationResultStatus status;
    private Integer attempts;
    private Long requestedAt;
    private String reason = null;
    private Long revision = null;

    public RevocationResult(
        String scheduleKey,
        String userId,
        Integer type,
        RevocationResultTrigger trigger,
        RevocationResultStatus status,
        Integer attempts,
        Long requestedAt,
        RevocationResultOptions options
    ) {
        this.scheduleKey = scheduleKey;
        this.userId = userId;
        this.type = type;
        this.trigger = trigger;
        this.status = status;
        this.attempts = attempts;
        this.requestedAt = requestedAt;
        this.reason = options.reason;
        this.revision = options.revision;
    }
    public RevocationResult(
        String scheduleKey,
        String userId,
        Integer type,
        RevocationResultTrigger trigger,
        RevocationResultStatus status,
        Integer attempts,
        Long requestedAt
    ) {
        this.scheduleKey = scheduleKey;
        this.userId = userId;
        this.type = type;
        this.trigger = trigger;
        this.status = status;
        this.attempts = attempts;
        this.requestedAt = requestedAt;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.scheduleKey != null) {
            properties.put("scheduleKey", this.scheduleKey);
        }
        if (this.userId != null) {
            properties.put("userId", this.userId);
        }
        if (this.type != null) {
            properties.put("type", this.type);
        }
        if (this.trigger != null) {
            properties.put("trigger", this.trigger.toString(
            ));
        }
        if (this.status != null) {
            properties.put("status", this.status.toString(
            ));
        }
        if (this.reason != null) {
            properties.put("reason", this.reason);
        }
        if (this.attempts != null) {
            properties.put("attempts", this.attempts);
        }
        if (this.requestedAt != null) {
            properties.put("requestedAt", this.requestedAt);
        }

        return properties;
    }
}
