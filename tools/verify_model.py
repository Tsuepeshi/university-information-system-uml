"""Проверка соответствия диаграммы классов (PlantUML) исходному Java-коду.

Скрипт извлекает из src/university/*.java классы, перечисления и объявления методов
и проверяет, что каждый класс и каждый метод присутствуют в models/class_diagram_code.puml.
Это подтверждает результат обратного инжиниринга: диаграмма классов соответствует коду.
"""
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "src" / "university"
PUML = (ROOT / "models" / "class_diagram_code.puml").read_text(encoding="utf-8")

METHOD_RE = re.compile(
    r"^\s*(?:public|protected|private)\s+(?:static\s+)?(?:abstract\s+)?(?:<[^>]+>\s+)?"
    r"(?:[\w<>\[\], .?]+?\s+)?(\w+)\s*\(([^)]*)\)\s*(?:throws\s+[\w, .]+)?\s*\{",
    re.MULTILINE,
)
TYPE_RE = re.compile(r"^\s*(?:public\s+)?(?:abstract\s+)?(class|enum|interface)\s+(\w+)", re.MULTILINE)

errors = []
classes = {}
for java in sorted(SRC.glob("*.java")):
    text = java.read_text(encoding="utf-8")
    type_match = TYPE_RE.search(text)
    if not type_match:
        continue
    kind, cls = type_match.groups()
    if cls in {"Main", "UniversitySelfTest"}:
        continue  # консольная точка входа и самотест не входят в предметную модель
    methods = []
    for m in METHOD_RE.finditer(text):
        name = m.group(1)
        if name in {"if", "for", "while", "switch", "catch", "try"}:
            continue
        methods.append(name)
    # Конструкторы имеют модификатор доступа и имя класса без возвращаемого типа
    ctor_re = re.compile(r"^\s*(?:public|protected|private)\s+" + re.escape(cls) + r"\s*\(", re.MULTILINE)
    ctors = len(ctor_re.findall(text))
    classes[cls] = {"kind": kind, "methods": methods, "ctors": ctors}
    if not re.search(r"\b" + re.escape(cls) + r"\b", PUML):
        errors.append(f"Класс {cls} отсутствует на диаграмме классов")
    for name in methods:
        if not re.search(r"\b" + re.escape(name) + r"\s*\(", PUML):
            errors.append(f"Метод {cls}.{name} отсутствует на диаграмме классов")

print(f"Проверено классов и перечислений: {len(classes)}")
for cls, info in classes.items():
    print(f"  {cls:24s} методов: {len(info['methods']):2d}  конструкторов: {info['ctors']}")
if errors:
    print("\nОБНАРУЖЕНЫ РАСХОЖДЕНИЯ:")
    for e in errors:
        print("  -", e)
    sys.exit(1)
print("\nДиаграмма классов полностью соответствует исходному коду.")
