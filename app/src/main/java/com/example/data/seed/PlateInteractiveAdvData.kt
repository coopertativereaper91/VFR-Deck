package com.example.data.seed

object PlateInteractiveAdvData {
    fun exploreItems(plate: ProcedurePlate): List<PlateExploreItem> = PlateInteractiveData.exploreItems(plate)
    fun trueFalseQuestions(plate: ProcedurePlate): List<ChartTrueFalseQuestion> = PlateInteractiveData.trueFalseQuestions(plate)
    fun briefSteps(plate: ProcedurePlate): List<BriefStep> = PlateInteractiveData.briefSteps(plate)
}
