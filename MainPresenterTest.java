package com.zuot.calculator;

import com.zuot.calculator.common.AppConfig;
import com.zuot.calculator.ui.MainContract;
import com.zuot.calculator.ui.MainPresenter;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * 主界面逻辑测试。
 *
 * @author AI-Generated
 */
public class MainPresenterTest {

    private MainContract.View mView;
    private MainPresenter mPresenter;

    @Before
    public void setUp() {
        mView = Mockito.mock(MainContract.View.class);
        mPresenter = new MainPresenter(mView);
    }

    @Test
    public void start_loadsEntryPage() {
        mPresenter.start();
        Mockito.verify(mView).loadPage(AppConfig.ENTRY_URL);
    }

    @Test
    public void handleBack_withHistory_keepsPageOpen() {
        assertTrue(mPresenter.handleBack(true));
        Mockito.verify(mView, Mockito.never()).closePage();
    }

    @Test
    public void handleBack_withoutHistory_closesPage() {
        assertFalse(mPresenter.handleBack(false));
        Mockito.verify(mView).closePage();
    }
}
