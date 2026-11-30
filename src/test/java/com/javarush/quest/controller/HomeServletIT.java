package com.javarush.quest.controller;

import com.javarush.quest.BaseIT;
import com.javarush.quest.config.constant.Schema.*;
import com.javarush.quest.controller.base.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

class HomeServletIT extends BaseIT {

    @Test
    @DisplayName("When get home then render view")
    void whenGetHomeThenRenderView() {
        HomeServlet homeServlet = context.getBean(HomeServlet.class);
        assertEquals(Response.view(), homeServlet.handleGet(request));
        verify(request).setAttribute(eq(Key.QUESTS), any(Collection.class));
    }
}
