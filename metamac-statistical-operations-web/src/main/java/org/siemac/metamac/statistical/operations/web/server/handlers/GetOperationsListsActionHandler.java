package org.siemac.metamac.statistical.operations.web.server.handlers;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.MissingResourceException;

import org.siemac.metamac.core.common.exception.MetamacException;
import org.siemac.metamac.core.common.lang.LocaleUtil;
import org.siemac.metamac.statistical.operations.core.conf.StatisticalOperationsConfigurationService;
import org.siemac.metamac.statistical.operations.core.dto.CollMethodDto;
import org.siemac.metamac.statistical.operations.core.dto.CostDto;
import org.siemac.metamac.statistical.operations.core.dto.InstanceTypeDto;
import org.siemac.metamac.statistical.operations.core.dto.OfficialityTypeDto;
import org.siemac.metamac.statistical.operations.core.dto.SurveySourceDto;
import org.siemac.metamac.statistical.operations.core.dto.SurveyTypeDto;
import org.siemac.metamac.statistical.operations.core.enume.domain.EdatosMigrationStatusEnum;
import org.siemac.metamac.statistical.operations.core.enume.domain.StatusEnum;
import org.siemac.metamac.statistical.operations.core.serviceapi.StatisticalOperationsServiceFacade;
import org.siemac.metamac.statistical.operations.web.shared.GetOperationsListsAction;
import org.siemac.metamac.statistical.operations.web.shared.GetOperationsListsResult;
import org.siemac.metamac.web.common.server.ServiceContextHolder;
import org.siemac.metamac.web.common.server.handlers.SecurityActionHandler;
import org.siemac.metamac.web.common.server.utils.WebExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.gwtplatform.dispatch.server.ExecutionContext;
import com.gwtplatform.dispatch.shared.ActionException;

@Component
public class GetOperationsListsActionHandler extends SecurityActionHandler<GetOperationsListsAction, GetOperationsListsResult> {

    private static final String                       ENUM_BUNDLE                         = "org.siemac.metamac.statistical.operations.web.client.OperationsWebCoreMessages";
    private static final String                       STATUS_ENUM_PREFIX                  = "statusEnum";
    private static final String                       EDATOS_MIGRATION_STATUS_ENUM_PREFIX = "edatosMigrationStatusEnum";

    @Autowired
    private StatisticalOperationsServiceFacade        statisticalOperationsServiceFacade;

    @Autowired
    private StatisticalOperationsConfigurationService configurationService;

    public GetOperationsListsActionHandler() {
        super(GetOperationsListsAction.class);
    }

    @Override
    public GetOperationsListsResult executeSecurityAction(GetOperationsListsAction action) throws ActionException {
        try {
            List<SurveyTypeDto> surveyTypeDtos = statisticalOperationsServiceFacade.findAllSurveyTypes(ServiceContextHolder.getCurrentServiceContext());
            List<InstanceTypeDto> instanceTypeDtos = statisticalOperationsServiceFacade.findAllInstanceTypes(ServiceContextHolder.getCurrentServiceContext());
            List<SurveySourceDto> surveySourceDtos = statisticalOperationsServiceFacade.findAllSurveySources(ServiceContextHolder.getCurrentServiceContext());
            List<OfficialityTypeDto> officialityTypeDtos = statisticalOperationsServiceFacade.findAllOfficialityTypes(ServiceContextHolder.getCurrentServiceContext());
            List<CollMethodDto> collMethodDtos = statisticalOperationsServiceFacade.findAllCollMethods(ServiceContextHolder.getCurrentServiceContext());
            List<CostDto> costDtos = statisticalOperationsServiceFacade.findAllCosts(ServiceContextHolder.getCurrentServiceContext());

            Locale editionLocale = configurationService.retrieveLanguageDefaultLocale();
            LinkedHashMap<String, String> statusEnumTranslations = buildStatusEnumTranslations(editionLocale);
            LinkedHashMap<String, String> edatosMigrationStatusEnumTranslations = buildEdatosMigrationStatusEnumTranslations(editionLocale);

            return new GetOperationsListsResult(surveyTypeDtos, instanceTypeDtos, surveySourceDtos, officialityTypeDtos, collMethodDtos, costDtos, statusEnumTranslations,
                    edatosMigrationStatusEnumTranslations);
        } catch (MetamacException e) {
            throw WebExceptionUtils.createMetamacWebException(e);
        }
    }

    private LinkedHashMap<String, String> buildStatusEnumTranslations(Locale locale) {
        LinkedHashMap<String, String> translations = new LinkedHashMap<String, String>();
        for (StatusEnum s : StatusEnum.values()) {
            translations.put(s.toString(), translate(STATUS_ENUM_PREFIX + s.getName(), s.getName(), locale));
        }
        return translations;
    }

    private LinkedHashMap<String, String> buildEdatosMigrationStatusEnumTranslations(Locale locale) {
        LinkedHashMap<String, String> translations = new LinkedHashMap<String, String>();
        for (EdatosMigrationStatusEnum s : EdatosMigrationStatusEnum.values()) {
            translations.put(s.toString(), translate(EDATOS_MIGRATION_STATUS_ENUM_PREFIX + s.getName(), s.getName(), locale));
        }
        return translations;
    }

    private String translate(String key, String fallback, Locale locale) {
        try {
            return LocaleUtil.getLocalizedMessageFromBundle(ENUM_BUNDLE, key, locale);
        } catch (MissingResourceException e) {
            return fallback;
        }
    }

    @Override
    public void undo(GetOperationsListsAction action, GetOperationsListsResult result, ExecutionContext context) throws ActionException {

    }

}
