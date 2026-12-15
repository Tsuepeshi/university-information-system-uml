# Прецеденты использования и трассировка

Моделируемая система — **«Университетская информационная система»**. Диаграмма прецедентов: [`models/use_case_diagram.puml`](../models/use_case_diagram.puml) ([PNG](../diagrams/use_case_diagram.png), [SVG](../diagrams/use_case_diagram.svg)).

## Акторы

Акторы — представители научно-педагогического состава университета (согласно замечанию к заданию).

| Актор | Описание | Прецеденты |
|---|---|---|
| Декан | руководит факультетом, работает со структурой, сотрудниками, проектами и курсами | UC-01…UC-11 |
| Научный сотрудник | прикрепляется к кафедрам, участвует в проектах, просматривает сведения | UC-01, UC-04, UC-06, UC-09, UC-10 |
| Преподаватель | ведёт курсы, просматривает нагрузку; частный случай научного сотрудника | UC-01, UC-09, UC-10 (наследуются через обобщение актёров) |

На диаграмме прецедентов Декан расположен слева, а Научный сотрудник и Преподаватель — справа, чтобы линии связей не пересекались. Преподаватель связан с Научным сотрудником отношением **обобщения актёров** (Преподаватель — частный случай Научного сотрудника) и наследует его прецеденты.

## Прецеденты

| ID | Прецедент | Акторы | Предусловие | Основной поток | Постусловие | Реализация в коде |
|---|---|---|---|---|---|---|
| UC-01 | Просмотреть структуру университета | Декан, Научный сотрудник, Преподаватель | структура создана | запросить факультеты → кафедры → прикреплённых сотрудников | выведена структура университета | `University.getFaculties`, `Faculty.getInstitutes`, `Institute.getResearchEmployees`, `University.getResearchEmployeesByInstitute` |
| UC-02 | Создать проект | Декан | название и даты заданы | ввести название, дату начала, дату окончания → создать проект | проект в состоянии `PLANNED` | `University.createProject`, конструктор `Project` |
| UC-03 | Запустить проект | Декан | проект в состоянии `PLANNED` | выбрать проект → запустить | проект в состоянии `ACTIVE` | `University.findProjectByName`, `Project.start` |
| UC-04 | Назначить научного сотрудника на проект | Декан, Научный сотрудник | сотрудник принят, проект создан | выбрать сотрудника и проект → указать часы → создать назначение | создан `ProjectAssignment` с часами, назначение добавлено в проект и сотруднику | `University.assignResearchToProject`, `ResearchEmployee.assignToProject`, `Project.addAssignment`, конструктор `ProjectAssignment` |
| UC-05 | Завершить проект | Декан | проект в состоянии `ACTIVE` | выбрать проект → завершить | проект в состоянии `COMPLETED` | `Project.complete` |
| UC-06 | Прикрепить научного сотрудника к кафедре | Декан, Научный сотрудник | сотрудник и кафедра существуют | выбрать сотрудника и кафедру → прикрепить | сотрудник прикреплён к кафедре | `ResearchEmployee.attachToInstitute`, `Institute.addResearchEmployee` |
| UC-07 | Создать учебный курс | Декан | номер курса уникален | ввести номер, название, часы в неделю → создать курс | курс доступен для назначения | `University.createCourse`, конструктор `Course` |
| UC-08 | Назначить преподавателя на курс | Декан | преподаватель принят, курс создан | выбрать преподавателя и курс → назначить | курс добавлен преподавателю, преподаватель добавлен курсу | `University.assignLecturerToCourse`, `Lecturer.assignCourse`, `Course.addLecturer` |
| UC-09 | Просмотреть нагрузку преподавателя | Декан, Научный сотрудник, Преподаватель | преподаватель и курсы существуют | запросить курсы и нагрузку | выведены курсы и сумма часов в неделю / часы в проектах | `Lecturer.getCourses`, `Lecturer.getWeeklyLoad`, `ResearchEmployee.getTotalProjectHours` |
| UC-10 | Найти сотрудника по социальному коду | Декан, Научный сотрудник, Преподаватель | сотрудник существует | ввести социальный код → найти | возвращена карточка сотрудника | `University.getEmployeeBySsn`, `University.getLecturerBySsn` |
| UC-11 | Назначить декана факультета | Декан | факультет и сотрудник существуют | выбрать факультет и сотрудника → назначить | факультет возглавляет декан | `University.assignDean`, `Faculty.setDean` |

## Поведенческие диаграммы и привязка к прецедентам

| Прецедент | Диаграмма | Файлы |
|---|---|---|
| UC-04 «Назначить научного сотрудника на проект» | последовательностей | [PNG](../diagrams/sequence_diagram_assign_project.png) · [SVG](../diagrams/sequence_diagram_assign_project.svg) · [PlantUML](../models/sequence_diagram_assign_project.puml) |
| UC-08 «Назначить преподавателя на курс» | последовательностей | [PNG](../diagrams/sequence_diagram_assign_course.png) · [SVG](../diagrams/sequence_diagram_assign_course.svg) · [PlantUML](../models/sequence_diagram_assign_course.puml) |
| UC-02, UC-03, UC-04, UC-05 (жизненный цикл проекта) | состояний | [PNG](../diagrams/state_diagram_project.png) · [SVG](../diagrams/state_diagram_project.svg) · [PlantUML](../models/state_diagram_project.puml) |
| UC-04 «Назначить научного сотрудника на проект» | активностей | [PNG](../diagrams/activity_diagram_assign_project.png) · [SVG](../diagrams/activity_diagram_assign_project.svg) · [PlantUML](../models/activity_diagram_assign_project.puml) |

## Согласованность диаграммы последовательностей UC-04 с моделью классов

Все участники диаграммы — объекты классов диаграммы классов, все сообщения — реально существующие методы:

| Сообщение на диаграмме | Метод в коде | Класс |
|---|---|---|
| `findEmployeeBySsn(ssn)` | `findEmployeeBySsn(String)` | `University` |
| `findProjectByName(projectName)` | `findProjectByName(String)` | `University` |
| `assignResearchToProject(researcher, project, hours)` | `assignResearchToProject(ResearchEmployee, Project, int)` | `University` |
| `assignToProject(project, hours)` | `assignToProject(Project, int)` | `ResearchEmployee` |
| `«create» ProjectAssignment(researcher, project, hours)` | конструктор `ProjectAssignment(ResearchEmployee, Project, int)` | `ProjectAssignment` |
| `addAssignment(assignment)` | `addAssignment(ProjectAssignment)` | `Project` |

## Согласованность диаграммы последовательностей UC-08 с моделью классов

| Сообщение на диаграмме | Метод в коде | Класс |
|---|---|---|
| `getLecturerBySsn(ssn)` | `getLecturerBySsn(String)` | `University` |
| `findCourseById(courseId)` | `findCourseById(String)` | `University` |
| `assignLecturerToCourse(lecturer, course)` | `assignLecturerToCourse(Lecturer, Course)` | `University` |
| `assignCourse(course)` | `assignCourse(Course)` | `Lecturer` |
| `addLecturer(this)` | `addLecturer(Lecturer)` | `Course` |

## Диаграмма состояний

Состояния проекта соответствуют перечислению `ProjectStatus`: `PLANNED`, `ACTIVE`, `COMPLETED`. Переходы выполняются только методами `Project`:

- `createProject(name, startDate, endDate)` → `PLANNED`;
- `start()` → `ACTIVE` (только из `PLANNED`);
- `addAssignment(assignment)` → самопереход в `ACTIVE`;
- `complete()` → `COMPLETED` (только из `ACTIVE`).

Нарушение порядка переходов приводит к `IllegalStateException`.

## Диаграмма активностей

Описывает поток UC-04: ввод данных деканом → проверка сотрудника и проекта в `University` → `ResearchEmployee.assignToProject(project, hours)` → создание `ProjectAssignment` → `Project.addAssignment(assignment)` → подтверждение. Ветви ошибок соответствуют исключениям `IllegalArgumentException` и `IllegalStateException`.
