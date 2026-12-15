# Сравнение исходной модели и модели после реинжиниринга

Сравниваются две диаграммы классов:

| Роль | Файл | Когда построена |
|---|---|---|
| Исходная модель | [class_diagram_model.puml](../models/class_diagram_model.puml) ([PNG](../diagrams/class_diagram_model.png), [SVG](../diagrams/class_diagram_model.svg)) | шаги 1–4, по текстовому анализу задания |
| Результат реинжиниринга | [class_diagram_code.puml](../models/class_diagram_code.puml) ([PNG](../diagrams/class_diagram_code.png), [SVG](../diagrams/class_diagram_code.svg)) | шаг 7, по исходному коду `src/university` |

Сравнение выполнено поэлементно: классы → атрибуты → отношения и кратности → методы. Дополнительно код собирается и проверяется тестами (`UniversitySelfTest`, 20 проверок) и скриптом `tools/verify_model.py`.

## Классы

| Класс | Исходная модель | Код |
|---|---|---|
| `University` | есть | есть |
| `Faculty` | есть | есть |
| `Institute` | есть | есть |
| `Employee` (абстрактный) | есть | есть |
| `AdministrativeEmployee` | есть | есть |
| `ResearchEmployee` | есть | есть |
| `Lecturer` | есть | есть |
| `Project` | есть | есть |
| `ProjectAssignment` | есть | есть |
| `Course` | есть | есть |
| `ProjectStatus` (enum) | есть | есть |

**Итог:** 10 классов + перечисление — совпадают, лишних или недостающих классов нет. `Main` и `UniversitySelfTest` — консольная точка входа и самотест, в предметную модель не входят.

## Атрибуты

| Класс | Атрибуты в обеих моделях и коде |
|---|---|
| `University` | `name`, `faculties`, `employees`, `projects`, `courses` |
| `Faculty` | `name`, `dean`, `institutes` |
| `Institute` | `name`, `address`, `faculty`, `researchEmployees` |
| `Employee` | `socialSecurityNumber`, `name`, `email` |
| `ResearchEmployee` | `researchArea`, `institutes`, `assignments` |
| `Lecturer` | `courses` |
| `Project` | `name`, `startDate`, `endDate`, `status`, `assignments` |
| `ProjectAssignment` | `researchEmployee`, `project`, `hours` |
| `Course` | `courseId`, `name`, `weeklyDuration`, `lecturers` |

Типы также совпадают: `String`, `int`, `LocalDate`, `List<...>`, `ProjectStatus`.

## Отношения и кратности

| Отношение | Исходная модель | В коде | Совпадение |
|---|---|---|---|
| `University` ◆— `Faculty` | композиция `1` — `1..*` | `List<Faculty>`, создание в `addFaculty` | да |
| `Faculty` ◆— `Institute` | композиция `1` — `1..*` | `List<Institute>`, создание в `addInstitute` | да |
| `Faculty` — `Employee` (декан) | ассоциация `1` — `0..1` | поле `dean` + `setDean` | да |
| `University` — `Employee` | ассоциация `1` — `0..*` | `List<Employee>` | да |
| `University` ◇— `Project` | агрегация `1` — `0..*` | `List<Project>` | да |
| `University` ◇— `Course` | агрегация `1` — `0..*` | `List<Course>` | да |
| `ResearchEmployee` — `Institute` | ассоциация `1..*` — `1..*` | `List<Institute>` + `attachToInstitute` | да |
| `Lecturer` — `Course` | ассоциация `0..*` — `0..*` | `List<Course>` + `List<Lecturer>` | да |
| `ResearchEmployee` — `Project` | ассоциация с ассоциативным классом `ProjectAssignment` (на диаграмме показана связями `ResearchEmployee 1 — 0..* ProjectAssignment` и `Project 1 — 0..* ProjectAssignment`) | `List<ProjectAssignment>` + поля ассоциативного класса | да |
| `Project.status` | значение перечисления `ProjectStatus` | поле `status` | да |
| `Employee` ← `AdministrativeEmployee`, `ResearchEmployee` | обобщение | `extends Employee` | да |
| `ResearchEmployee` ← `Lecturer` | обобщение | `extends ResearchEmployee` | да |

**Итог:** все связи и кратности совпадают, новых отношений в коде не появилось.

## Методы

Бизнес-методы исходной модели присутствуют в коде и используются в сценариях:

`addFaculty`, `findFacultyByName`, `hireEmployee`, `getEmployeeBySsn`, `getEmployeeByName`, `getLecturerBySsn`, `getEmployeeCount`, `assignDean`, `createProject`, `findProjectByName`, `assignResearchToProject`, `createCourse`, `findCourseById`, `assignLecturerToCourse`, `getResearchEmployeesByInstitute`, `setDean`, `getDean`, `addInstitute`, `findInstituteByName`, `addResearchEmployee`, `getResearchEmployees`, `getResearchArea`, `setResearchArea`, `attachToInstitute`, `getInstitutes`, `assignToProject`, `getAssignments`, `getTotalProjectHours`, `assignCourse`, `getCourses`, `getWeeklyLoad`, `start`, `complete`, `addAssignment`, `getAssignments`, `getTotalHours`, `getHours`, `setHours`, `addLecturer`, `getLecturers`.

В диаграмме по коду дополнительно показаны служебные элементы:

- конструкторы классов;
- геттеры и сеттеры (`getName`, `getInstitutes`, `setEmail`, ...);
- переопределённый `toString()`.

Эти методы не меняют предметную модель: они обеспечивают инкапсуляцию и вывод данных. Ни один бизнес-метод из исходной модели не потерян.

## Вывод

| Проверка | Результат |
|---|---|
| Классы | совпадают (10 классов + enum) |
| Атрибуты и типы | совпадают |
| Отношения и кратности | совпадают |
| Бизнес-методы | совпадают |
| Различия | только служебные методы реализации (конструкторы, `toString`) |

Реинжиниринг подтверждает: код соответствует исходной модели. Проверка выполняется автоматически:

```bash
python tools/verify_model.py
```

Ожидаемый результат: `Диаграмма классов полностью соответствует исходному коду.`
