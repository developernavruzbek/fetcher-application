package org.example.fetcherapplication

data class HhVacancyResponse(val items: List<HhVacancyItem>)

data class HhVacancyItem(
    val id: String,
    val name: String,
    val description: String?,
    val published_at: String?,
    val archived: Boolean?,
    val area: HhArea?,
    val salary: HhSalary?,
    val employer: HhEmployer?,
    val address: HhAddress?,
    val key_skills: List<HhSkill>?,
    val specializations: List<HhSpecialization>?,
    val professional_roles: List<HhRole>?,
    val languages: List<HhLanguage>?,
    val contacts: HhContacts?,
    val department: HhDepartment?
)

data class HhArea(
    val id: String?,
    val name: String?)

data class HhSalary(val from: Int?,
                    val to: Int?,
                    val currency: String?)


data class HhEmployer(val id: String,
                      val name: String,
                      val url: String?,
                      val trusted: Boolean?)

data class HhAddress(val city: String?,
                     val street: String?,
                     val building: String?,
                     val lat: Double?,
                     val lng: Double?)

data class HhSkill(val name: String)

data class HhSpecialization(val id: String,
                            val name: String)

data class HhRole(val id: String,
                  val name: String)

data class HhLanguage(val id: String,
                      val name: String,
                      val level: String?)

data class HhContacts(val name: String?,
                      val email: String?,
                      val phone: String?)

data class HhDepartment(val id: String?,
                        val name: String?)

