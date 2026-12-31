package com.ai_product_discovery.ai_product_discovery.service.Impl;


import com.ai_product_discovery.ai_product_discovery.dto.ProductSearchRequest;
import org.springframework.ai.vectorstore.filter.Filter;
import org.springframework.ai.vectorstore.filter.FilterExpressionBuilder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductFilterBuilder {


    public Filter.Expression build(ProductSearchRequest productSearchRequest)
    {
        FilterExpressionBuilder expressionBuilder = new FilterExpressionBuilder();
        List<FilterExpressionBuilder.Op> filterExpressionBuilderList = new ArrayList<>();

        if (productSearchRequest.getCategory() != null)
        {
            filterExpressionBuilderList.add(expressionBuilder.eq("category",productSearchRequest.getCategory()));
        }

        if (productSearchRequest.getBrand() != null)
        {
            filterExpressionBuilderList.add(expressionBuilder.eq("brand",productSearchRequest.getBrand()));
        }

        if (filterExpressionBuilderList.isEmpty())
        {
            return null;
        }

        FilterExpressionBuilder.Op combined = filterExpressionBuilderList.get(0);

        for (int i =1;i<filterExpressionBuilderList.size();i++)
        {
            combined = expressionBuilder.and(combined,filterExpressionBuilderList.get(i));
        }

        return combined.build();
    }
}
