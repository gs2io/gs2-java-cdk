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
package io.gs2.cdk.formation.model;
import io.gs2.cdk.formation.model.SlotModel;
import io.gs2.cdk.formation.model.options.FormModelOptions;
import io.gs2.cdk.formation.model.options.FormModelEnableUniquePropertyIdIsEnableOptions;
import io.gs2.cdk.formation.model.options.FormModelEnableUniquePropertyIdIsDisableOptions;
import io.gs2.cdk.formation.model.enums.FormModelEnableUniquePropertyId;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

public class FormModel {
    private String name;
    private List<SlotModel> slots;
    private FormModelEnableUniquePropertyId enableUniquePropertyId;
    private String metadata = null;
    private String uniquePropertyIdRegex = null;

    public FormModel(
        String name,
        List<SlotModel> slots,
        FormModelEnableUniquePropertyId enableUniquePropertyId,
        FormModelOptions options
    ) {
        this.name = name;
        this.slots = slots;
        this.enableUniquePropertyId = enableUniquePropertyId;
        this.metadata = options.metadata;
        this.uniquePropertyIdRegex = options.uniquePropertyIdRegex;
    }
    public FormModel(
        String name,
        List<SlotModel> slots,
        FormModelEnableUniquePropertyId enableUniquePropertyId
    ) {
        this.name = name;
        this.slots = slots;
        this.enableUniquePropertyId = enableUniquePropertyId;
    }

    public static FormModel enableUniquePropertyIdIsEnable(
        String name,
        List<SlotModel> slots,
        FormModelEnableUniquePropertyIdIsEnableOptions options
    ) {
        return (new FormModel(
            name,
            slots,
            FormModelEnableUniquePropertyId.ENABLE,
            new FormModelOptions()
                .withMetadata(options.metadata)
                .withUniquePropertyIdRegex(options.uniquePropertyIdRegex)
        ));
    }


    public static FormModel enableUniquePropertyIdIsEnable(
        String name,
        List<SlotModel> slots
    ) {
        return (new FormModel(
            name,
            slots,
            FormModelEnableUniquePropertyId.ENABLE
        ));
    }

    public static FormModel enableUniquePropertyIdIsDisable(
        String name,
        List<SlotModel> slots,
        FormModelEnableUniquePropertyIdIsDisableOptions options
    ) {
        return (new FormModel(
            name,
            slots,
            FormModelEnableUniquePropertyId.DISABLE,
            new FormModelOptions()
                .withMetadata(options.metadata)
                .withUniquePropertyIdRegex(options.uniquePropertyIdRegex)
        ));
    }


    public static FormModel enableUniquePropertyIdIsDisable(
        String name,
        List<SlotModel> slots
    ) {
        return (new FormModel(
            name,
            slots,
            FormModelEnableUniquePropertyId.DISABLE
        ));
    }

    public Map<String, Object> properties(
    ) {
        var properties = new HashMap<String, Object>();

        if (this.name != null) {
            properties.put("name", this.name);
        }
        if (this.metadata != null) {
            properties.put("metadata", this.metadata);
        }
        if (this.slots != null) {
            properties.put("slots", this.slots.stream().map(v -> v.properties(
                    )).collect(Collectors.toList()));
        }
        if (this.enableUniquePropertyId != null) {
            properties.put("enableUniquePropertyId", this.enableUniquePropertyId.toString(
            ));
        }
        if (this.uniquePropertyIdRegex != null) {
            properties.put("uniquePropertyIdRegex", this.uniquePropertyIdRegex);
        }

        return properties;
    }
}
