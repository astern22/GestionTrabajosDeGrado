package com.gtg.processesms.domain.port.out;

import com.gtg.processesms.domain.model.EvaluacionAggregate;

public interface EvaluacionRepositoryPort {
    EvaluacionAggregate save(EvaluacionAggregate evaluacion);
}
