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
package io.gs2.cdk.experience.model;
import io.gs2.cdk.experience.model.options.LevelSyncSettingOptions;
import io.gs2.cdk.experience.model.enums.LevelSyncSettingExceedRankCap;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class LevelSyncSetting {
    private Integer sourceCount;
    private Integer initialCapacity;
    private Integer maxCapacity;
    private LevelSyncSettingExceedRankCap exceedRankCap;

    public LevelSyncSetting(
        Integer sourceCount,
        Integer initialCapacity,
        Integer maxCapacity,
        LevelSyncSettingExceedRankCap exceedRankCap,
        LevelSyncSettingOptions options
    ) {
        this.sourceCount = sourceCount;
        this.initialCapacity = initialCapacity;
        this.maxCapacity = maxCapacity;
        this.exceedRankCap = exceedRankCap;
    }
    public LevelSyncSetting(
        Integer sourceCount,
        Integer initialCapacity,
        Integer maxCapacity,
        LevelSyncSettingExceedRankCap exceedRankCap
    ) {
        this.sourceCount = sourceCount;
        this.initialCapacity = initialCapacity;
        this.maxCapacity = maxCapacity;
        this.exceedRankCap = exceedRankCap;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.sourceCount != null) {
            properties.put("sourceCount", this.sourceCount);
        }
        if (this.initialCapacity != null) {
            properties.put("initialCapacity", this.initialCapacity);
        }
        if (this.maxCapacity != null) {
            properties.put("maxCapacity", this.maxCapacity);
        }
        if (this.exceedRankCap != null) {
            properties.put("exceedRankCap", this.exceedRankCap.toString(
            ));
        }

        return properties;
    }
}
