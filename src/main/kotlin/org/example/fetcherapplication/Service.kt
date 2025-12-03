package org.example.fetcherapplication

import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class VacancyService(
    private val hhClient: HhClient,
    private val employerRepository: EmployerRepository,
    private val vacancyRepository: VacancyRepository,
    private val vacancyAddressRepository: VacancyAddressRepository,
    private val vacancySkillsRepository: VacancyKeySkillRepository,
    private val vacancySpecializationRepository: VacancySpecializationRepository,
    private val vacancyProfessionalRoleRepository: VacancyProfessionalRoleRepository,
    private val vacancyLanguageRepository: VacancyLanguageRepository,
    private val vacancyContactRepository: VacancyContactRepository,
    private val vacancyDepartmentRepository: VacancyDepartmentRepository
) {

    @MeasureExecutionTime
    @Transactional
    fun fetchAndSave(keyword: String) {
        val response = hhClient.searchVacancies(keyword)

        response.items.forEach { dto ->

            val employer = dto.employer?.let {
                employerRepository.findById(it.id).orElseGet {
                    EmployerEntity(
                        id = it.id,
                        name = it.name,
                        url = it.url,
                        trusted = it.trusted
                    )
                }
            }


            val vacancy = VacancyEntity(
                id = dto.id,
                name = dto.name,
                description = dto.description,
                publishedAt = dto.published_at,
                archived = dto.archived,
                areaId = dto.area?.id,
                areaName = dto.area?.name,
                salaryFrom = dto.salary?.from,
                salaryTo = dto.salary?.to,
                currency = dto.salary?.currency,
                employer = employer
            )
            vacancyRepository.save(vacancy) // employer cascade orqali saqlanadi

            dto.address?.let {
                vacancyAddressRepository.save(
                    VacancyAddressEntity(
                        city = it.city,
                        street = it.street,
                        building = it.building,
                        lat = it.lat,
                        lng = it.lng,
                        vacancy = vacancy
                    )
                )
            }

            dto.key_skills?.forEach {
                vacancySkillsRepository.save(
                    VacancyKeySkillEntity(skillName = it.name, vacancy = vacancy)
                )
            }

            dto.specializations?.forEach {
                vacancySpecializationRepository.save(
                    VacancySpecializationEntity(specId = it.id, specName = it.name, vacancy = vacancy)
                )
            }

            dto.professional_roles?.forEach {
                vacancyProfessionalRoleRepository.save(
                    VacancyProfessionalRoleEntity(roleId = it.id, roleName = it.name, vacancy = vacancy)
                )
            }

            dto.languages?.forEach {
                vacancyLanguageRepository.save(
                    VacancyLanguageEntity(langId = it.id, langName = it.name, level = it.level, vacancy = vacancy)
                )
            }

            dto.contacts?.let {
                vacancyContactRepository.save(
                    VacancyContactEntity(name = it.name, email = it.email, phone = it.phone, vacancy = vacancy)
                )
            }

            dto.department?.let {
                vacancyDepartmentRepository.save(
                    VacancyDepartmentEntity(depId = it.id, depName = it.name, vacancy = vacancy)
                )
            }
        }
    }
}
