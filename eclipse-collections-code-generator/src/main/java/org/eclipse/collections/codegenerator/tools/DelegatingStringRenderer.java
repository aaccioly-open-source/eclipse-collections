/*
 * Copyright (c) 2021 Goldman Sachs.
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * and Eclipse Distribution License v. 1.0 which accompany this distribution.
 * The Eclipse Public License is available at http://www.eclipse.org/legal/epl-v10.html
 * and the Eclipse Distribution License is available at
 * http://www.eclipse.org/org/documents/edl-v10.php.
 */

package org.eclipse.collections.codegenerator.tools;

import java.util.Locale;

import org.stringtemplate.v4.AttributeRenderer;
import org.stringtemplate.v4.NumberRenderer;
import org.stringtemplate.v4.StringRenderer;

/**
 * Selects a renderer for category links, integer literals and ordinary strings.
 */
public final class DelegatingStringRenderer implements AttributeRenderer<String>
{
    private final AttributeRenderer<String> categoryLinkRenderer = new CategoryLinkRenderer();
    private final AttributeRenderer<Object> numberRenderer = new NumberRenderer();
    private final AttributeRenderer<Object> stringRenderer = new StringRenderer();

    @Override
    public String toString(String value, String formatString, Locale locale)
    {
        if ("categoryLinks".equals(formatString))
        {
            return this.categoryLinkRenderer.toString(value, formatString, locale);
        }
        try
        {
            Integer integer = Integer.valueOf(value);
            return this.numberRenderer.toString(integer, formatString, locale);
        }
        catch (NumberFormatException ignored)
        {
            return this.stringRenderer.toString(value, formatString, locale);
        }
    }
}
