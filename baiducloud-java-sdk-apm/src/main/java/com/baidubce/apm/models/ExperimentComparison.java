package com.baidubce.apm.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ExperimentComparison {
    /**
     * datasetRecord
     */
    private ExperimentDatasetRecord datasetRecord;

    /**
     * 实验记录结果。
     */
    private List<ComparedExperimentRun> experimentResults;

    public ExperimentComparison setDatasetRecord(ExperimentDatasetRecord datasetRecord) {
        this.datasetRecord = datasetRecord;
        return this;
    }

    public ExperimentDatasetRecord getDatasetRecord() {
        return this.datasetRecord;
    }

    public ExperimentComparison setExperimentResults(List<ComparedExperimentRun> experimentResults) {
        this.experimentResults = experimentResults;
        return this;
    }

    public List<ComparedExperimentRun> getExperimentResults() {
        return this.experimentResults;
    }

    @Override
    public String toString() {
        return "ExperimentComparison{" + "datasetRecord=" + datasetRecord + "\n" + "experimentResults=" + experimentResults + "\n" + "}";
    }

}