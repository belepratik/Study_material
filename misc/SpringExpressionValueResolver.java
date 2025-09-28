package com.tmobile.scheduler.expressionparser;

import java.util.Map;

import org.slf4j.event.Level;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.Expression;
import org.springframework.expression.ExpressionParser;
import org.springframework.expression.spel.SpelEvaluationException;
import org.springframework.expression.spel.SpelParseException;
import org.springframework.expression.spel.support.StandardEvaluationContext;
import org.springframework.stereotype.Component;

import com.tmobile.promo.common.logs.PromoLogger;
import com.tmobile.scheduler.exception.ScheduledTriggerJobException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class SpringExpressionValueResolver {

	@Autowired
	private PromoLogger promoLogger;

	@Autowired
	private ExpressionParser expressionParser;

	@Autowired
	private StandardEvaluationContext evaluationcontext;

	public Object resolve(String sourceAttribute, Map<String, Object> variables) {
		try {
			evaluationcontext.setVariables(variables);
			Expression expression = expressionParser.parseExpression(sourceAttribute);
			return expression.getValue(evaluationcontext);
		} catch (SpelEvaluationException spelEvaluationException) {
			promoLogger.logger(log, Level.ERROR, "Resolver not found for expression [{}], Exception: [{}]",
					sourceAttribute, spelEvaluationException);
			throw new ScheduledTriggerJobException(spelEvaluationException.getMessage(), spelEvaluationException);
		} catch (SpelParseException spelParseException) {
			promoLogger.logger(log, Level.ERROR, "Provided expression [{}] is invalid, Exception: [{}]",
					sourceAttribute, spelParseException);
			throw new ScheduledTriggerJobException(spelParseException.getMessage(), spelParseException);
		}
	}

	public Object resolve(String sourceAttribute, StandardEvaluationContext evaluationcontext) {
		try {
			Expression expression = expressionParser.parseExpression(sourceAttribute);
			return expression.getValue(evaluationcontext);
		} catch (SpelEvaluationException spelEvaluationException) {
			promoLogger.logger(log, Level.ERROR, "Resolver not found for expression [{}], Exception: [{}]",
					sourceAttribute, spelEvaluationException);
			throw new ScheduledTriggerJobException(spelEvaluationException.getMessage(), spelEvaluationException);
		} catch (SpelParseException spelParseException) {
			promoLogger.logger(log, Level.ERROR, "Provided expression [{}] is invalid, Exception: [{}]",
					sourceAttribute, spelParseException);
			throw new ScheduledTriggerJobException(spelParseException.getMessage(), spelParseException);
		}
	}
}
