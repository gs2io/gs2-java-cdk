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
package io.gs2.cdk.formation.model.options;
import io.gs2.cdk.formation.model.SlotModel;
import io.gs2.cdk.formation.model.enums.PropertyFormModelEnableUniquePropertyId;

import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class PropertyFormModelEnableUniquePropertyIdIsDisableOptions {
    public String metadata;
    public String uniquePropertyIdRegex;
    
    public PropertyFormModelEnableUniquePropertyIdIsDisableOptions withMetadata(
        String metadata
    ) {
        this.metadata = metadata;
        return this;
    }
    
    public PropertyFormModelEnableUniquePropertyIdIsDisableOptions withUniquePropertyIdRegex(
        String uniquePropertyIdRegex
    ) {
        this.uniquePropertyIdRegex = uniquePropertyIdRegex;
        return this;
    }
}
