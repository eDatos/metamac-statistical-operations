package org.siemac.metamac.statistical.operations.web.client;

import org.siemac.metamac.web.common.client.utils.I18nEnumMessagesBundle;

import com.google.gwt.core.client.GWT;
import com.google.gwt.resources.client.ClientBundle;
import com.google.gwt.resources.client.TextResource;

public interface OperationsEnumBundle extends ClientBundle, I18nEnumMessagesBundle {

    OperationsEnumBundle ENUM_BUNDLE = GWT.create(OperationsEnumBundle.class);

    @Source("OperationsWebCoreMessages_es.properties")
    TextResource messagesEs();

    @Source("OperationsWebCoreMessages_en.properties")
    TextResource messagesEn();

    @Source("OperationsWebCoreMessages_ca.properties")
    TextResource messagesCa();

    @Source("OperationsWebCoreMessages_pt.properties")
    TextResource messagesPt();
}
