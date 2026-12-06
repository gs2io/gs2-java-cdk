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
package io.gs2.cdk.mission.model;
import io.gs2.cdk.mission.model.options.CompletedMissionTaskOptions;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class CompletedMissionTask {
    private String missionGroupName;
    private String missionTaskName;

    public CompletedMissionTask(
        String missionGroupName,
        String missionTaskName,
        CompletedMissionTaskOptions options
    ) {
        this.missionGroupName = missionGroupName;
        this.missionTaskName = missionTaskName;
    }
    public CompletedMissionTask(
        String missionGroupName,
        String missionTaskName
    ) {
        this.missionGroupName = missionGroupName;
        this.missionTaskName = missionTaskName;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.missionGroupName != null) {
            properties.put("missionGroupName", this.missionGroupName);
        }
        if (this.missionTaskName != null) {
            properties.put("missionTaskName", this.missionTaskName);
        }

        return properties;
    }
}
