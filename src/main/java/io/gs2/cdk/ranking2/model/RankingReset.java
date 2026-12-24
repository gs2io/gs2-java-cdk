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
import io.gs2.cdk.ranking2.model.options.RankingResetOptions;
import io.gs2.cdk.ranking2.model.enums.RankingResetRankingType;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class RankingReset {
    private RankingResetRankingType rankingType;
    private String rankingName;
    private Long season;
    private Long resetAt;
    private Integer generation;
    private Integer cleanedGeneration;

    public RankingReset(
        RankingResetRankingType rankingType,
        String rankingName,
        Long season,
        Long resetAt,
        Integer generation,
        Integer cleanedGeneration,
        RankingResetOptions options
    ) {
        this.rankingType = rankingType;
        this.rankingName = rankingName;
        this.season = season;
        this.resetAt = resetAt;
        this.generation = generation;
        this.cleanedGeneration = cleanedGeneration;
    }
    public RankingReset(
        RankingResetRankingType rankingType,
        String rankingName,
        Long season,
        Long resetAt,
        Integer generation,
        Integer cleanedGeneration
    ) {
        this.rankingType = rankingType;
        this.rankingName = rankingName;
        this.season = season;
        this.resetAt = resetAt;
        this.generation = generation;
        this.cleanedGeneration = cleanedGeneration;
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.rankingType != null) {
            properties.put("rankingType", this.rankingType.toString(
            ));
        }
        if (this.rankingName != null) {
            properties.put("rankingName", this.rankingName);
        }
        if (this.season != null) {
            properties.put("season", this.season);
        }
        if (this.resetAt != null) {
            properties.put("resetAt", this.resetAt);
        }
        if (this.generation != null) {
            properties.put("generation", this.generation);
        }
        if (this.cleanedGeneration != null) {
            properties.put("cleanedGeneration", this.cleanedGeneration);
        }

        return properties;
    }
}
