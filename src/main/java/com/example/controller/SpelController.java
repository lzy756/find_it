package com.example.controller;

import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/spel")
public class SpelController {

    private static final Logger logger = LoggerFactory.getLogger(SpelController.class);
    private final ExpressionParser parser = new SpelExpressionParser();
    private final StandardEvaluationContext context = new StandardEvaluationContext();

    /**
     * 解析SPEL表达式
     * @param expression 要解析的SPEL表达式
     * @return 解析结果
     */
    @GetMapping("/parse")
    public Object parseExpression(@RequestParam String expression) throws Exception{
        logger.info("解析SPEL表达式: {}", expression);

        // 解析并计算表达式
        Expression exp = parser.parseExpression(expression);
        Object result = exp.getValue(context);

        logger.info("SPEL表达式解析结果: {}", result);
        return result;
    }

    /**
     * 解析SPEL表达式并指定返回类型
     * @param expression 要解析的SPEL表达式
     * @param type 期望的返回类型 (string, int, boolean, double)
     * @return 解析结果
     */
    @GetMapping("/parseWithType")
    public Object parseExpressionWithType(
            @RequestParam String expression, 
            @RequestParam(defaultValue = "string") String type) {
        try {
            logger.info("解析SPEL表达式: {}, 期望类型: {}", expression, type);
            
            Expression exp = parser.parseExpression(expression);
            Object result;
            
            switch (type.toLowerCase()) {
                case "int":
                case "integer":
                    result = exp.getValue(context, Integer.class);
                    break;
                case "boolean":
                    result = exp.getValue(context, Boolean.class);
                    break;
                case "double":
                    result = exp.getValue(context, Double.class);
                    break;
                case "string":
                default:
                    result = exp.getValue(context, String.class);
                    break;
            }
            
            logger.info("SPEL表达式解析结果: {}", result);
            return result;
        } catch (Exception e) {
            logger.error("SPEL表达式解析失败: {}", e.getMessage());
            return "解析失败: " + e.getMessage();
        }
    }

    /**
     * 在指定上下文中解析SPEL表达式
     * @param expression 要解析的SPEL表达式
     * @param variableName 变量名
     * @param variableValue 变量值
     * @return 解析结果
     */
    @GetMapping("/parseWithContext")
    public Object parseExpressionWithContext(
            @RequestParam String expression,
            @RequestParam(required = false) String variableName,
            @RequestParam(required = false) String variableValue) {
        try {
            logger.info("解析SPEL表达式: {}, 变量: {} = {}", expression, variableName, variableValue);
            
            // 创建新的评估上下文
            StandardEvaluationContext evalContext = new StandardEvaluationContext();
            
            // 如果提供了变量，则设置到上下文中
            if (variableName != null && variableValue != null) {
                evalContext.setVariable(variableName, variableValue);
            }
            
            Expression exp = parser.parseExpression(expression);
            Object result = exp.getValue(evalContext);
            
            logger.info("SPEL表达式解析结果: {}", result);
            return result;
        } catch (Exception e) {
            logger.error("SPEL表达式解析失败: {}", e.getMessage());
            return "解析失败: " + e.getMessage();
        }
    }
}