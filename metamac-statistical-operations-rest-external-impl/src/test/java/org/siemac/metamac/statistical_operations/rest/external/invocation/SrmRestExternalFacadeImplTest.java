package org.siemac.metamac.statistical_operations.rest.external.invocation;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.Matchers.anyString;
import static org.mockito.Matchers.isNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyZeroInteractions;
import static org.mockito.Mockito.when;

import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.siemac.metamac.rest.structural_resources.v1_0.domain.CategoryResource;
import org.siemac.metamac.rest.structural_resources.v1_0.domain.Categories;
import org.siemac.metamac.srm.rest.external.v1_0.service.SrmRestExternalFacadeV10;

/**
 * EDATOS-6058: regression test for the fallback used when a category code is not found in the bulk map
 * (Do2RestExternalMapperV10Impl.getSubjectAreaFromCache -> getCategoryByCategoryElement). Before this fix,
 * retrieveCategoryByCategoryElement() asked findCategories() for an unfiltered, unlimited page (the server's
 * default, ~25 results) instead of the one category actually requested.
 */
public class SrmRestExternalFacadeImplTest {

    private static final String CATEGORY_SCHEME_URN = "urn:sdmx:org.sdmx.infomodel.categoryscheme.CategoryScheme=ISTAC:TEMAS_CANARIAS(01.001)";

    @Mock
    private MetamacApisLocator          restApiLocator;

    @Mock
    private SrmRestExternalFacadeV10    srmRestExternalFacadeV10;

    @InjectMocks
    private SrmRestExternalFacadeImpl   srmRestExternalFacade = new SrmRestExternalFacadeImpl();

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        when(restApiLocator.getSrmRestExternalFacadeV10()).thenReturn(srmRestExternalFacadeV10);
    }

    @Test
    public void testRetrieveCategoryByCategoryElementFiltersByCategoryElementCode() throws Exception {
        when(srmRestExternalFacadeV10.findCategories(anyString(), anyString(), anyString(), anyString(), isNull(String.class), isNull(String.class), isNull(String.class), anyString()))
                .thenReturn(new Categories());

        srmRestExternalFacade.retrieveCategoryByCategoryElement(CATEGORY_SCHEME_URN, "DEMOGRAFIA_NIVEL_1");

        ArgumentCaptor<String> queryCaptor = ArgumentCaptor.forClass(String.class);
        verify(srmRestExternalFacadeV10).findCategories(anyString(), anyString(), anyString(), queryCaptor.capture(), isNull(String.class), isNull(String.class), isNull(String.class), anyString());
        assertEquals("CATEGORY_ELEMENT_CODE EQ \"DEMOGRAFIA_NIVEL_1\"", queryCaptor.getValue());
    }

    @Test
    public void testRetrieveCategoryByCategoryElementReturnsNullWhenCodeContainsDoubleQuote() throws Exception {
        // The query grammar (RestQueryLexer.g) has no escaping for quotes inside a string literal,
        // so a code containing one can never be represented safely - must never reach findCategories()
        CategoryResource result = srmRestExternalFacade.retrieveCategoryByCategoryElement(CATEGORY_SCHEME_URN, "FOO\"BAR");

        assertNull(result);
        verifyZeroInteractions(srmRestExternalFacadeV10);
    }
}
