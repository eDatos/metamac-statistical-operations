package org.siemac.metamac.statistical_operations.rest.internal.invocation;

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
import org.siemac.metamac.rest.structural_resources_internal.v1_0.domain.CategoryResourceInternal;
import org.siemac.metamac.rest.structural_resources_internal.v1_0.domain.Categories;
import org.siemac.metamac.srm.rest.internal.v1_0.service.SrmRestInternalFacadeV10;

/**
 * EDATOS-6058: same regression test as SrmRestExternalFacadeImplTest, for the internal API counterpart,
 * which had the exact same bug (both methods were introduced together in the same commit, EDATOS-4425).
 */
public class SrmRestInternalFacadeImplTest {

    private static final String CATEGORY_SCHEME_URN = "urn:sdmx:org.sdmx.infomodel.categoryscheme.CategoryScheme=ISTAC:TEMAS_CANARIAS(01.001)";

    @Mock
    private MetamacApisLocator          restApiLocator;

    @Mock
    private SrmRestInternalFacadeV10    srmRestInternalFacadeV10;

    @InjectMocks
    private SrmRestInternalFacadeImpl   srmRestInternalFacade = new SrmRestInternalFacadeImpl();

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        when(restApiLocator.getSrmRestInternalFacadeV10()).thenReturn(srmRestInternalFacadeV10);
    }

    @Test
    public void testRetrieveCategoryByCategoryElementFiltersByCategoryElementCode() throws Exception {
        when(srmRestInternalFacadeV10.findCategories(anyString(), anyString(), anyString(), anyString(), isNull(String.class), isNull(String.class), isNull(String.class), anyString()))
                .thenReturn(new Categories());

        srmRestInternalFacade.retrieveCategoryByCategoryElement(CATEGORY_SCHEME_URN, "DEMOGRAFIA_NIVEL_1");

        ArgumentCaptor<String> queryCaptor = ArgumentCaptor.forClass(String.class);
        verify(srmRestInternalFacadeV10).findCategories(anyString(), anyString(), anyString(), queryCaptor.capture(), isNull(String.class), isNull(String.class), isNull(String.class), anyString());
        assertEquals("CATEGORY_ELEMENT_CODE EQ \"DEMOGRAFIA_NIVEL_1\"", queryCaptor.getValue());
    }

    @Test
    public void testRetrieveCategoryByCategoryElementReturnsNullWhenCodeContainsDoubleQuote() throws Exception {
        // The query grammar (RestQueryLexer.g) has no escaping for quotes inside a string literal,
        // so a code containing one can never be represented safely - must never reach findCategories()
        CategoryResourceInternal result = srmRestInternalFacade.retrieveCategoryByCategoryElement(CATEGORY_SCHEME_URN, "FOO\"BAR");

        assertNull(result);
        verifyZeroInteractions(srmRestInternalFacadeV10);
    }
}
