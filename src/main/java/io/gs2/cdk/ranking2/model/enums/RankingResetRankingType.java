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

package io.gs2.cdk.ranking2.model.enums;


public enum RankingResetRankingType {
    GLOBAL,
    CLUSTER,
    SUBSCRIBE;

    public String toString() {
        switch (this) {
            case GLOBAL:
                return "global";
            case CLUSTER:
                return "cluster";
            case SUBSCRIBE:
                return "subscribe";
        }
        return "unknown";
    }
}
