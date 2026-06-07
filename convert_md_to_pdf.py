from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, Preformatted
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.enums import TA_LEFT
from reportlab.lib.pagesizes import A4
from reportlab.lib.units import mm
from reportlab.lib import colors
import re

input_file = 'DOCUMENTACION_TECNICA.md'
output_file = 'DOCUMENTACION_TECNICA.pdf'

styles = getSampleStyleSheet()
styles.add(ParagraphStyle(name='DocHeading1', parent=styles['Heading1'], fontSize=18, leading=22, spaceAfter=12))
styles.add(ParagraphStyle(name='DocHeading2', parent=styles['Heading2'], fontSize=16, leading=20, spaceAfter=10))
styles.add(ParagraphStyle(name='DocHeading3', parent=styles['Heading3'], fontSize=14, leading=18, spaceAfter=8))
styles.add(ParagraphStyle(name='DocBodyText', parent=styles['BodyText'], fontSize=10.5, leading=14, spaceAfter=6))
styles.add(ParagraphStyle(name='DocBullet', parent=styles['BodyText'], leftIndent=12, bulletIndent=0, bulletFontName='Helvetica', fontSize=10.5, leading=14, spaceAfter=4))
styles.add(ParagraphStyle(name='DocCode', parent=styles['Code'], fontName='Courier', fontSize=8.5, leading=11, backColor=colors.whitesmoke, borderPadding=4, leftIndent=6, rightIndent=6, spaceAfter=6))
styles.add(ParagraphStyle(name='DocBlockQuote', parent=styles['BodyText'], leftIndent=12, textColor=colors.darkslategray, italic=True, spaceAfter=6))

with open(input_file, 'r', encoding='utf-8') as f:
    lines = f.read().splitlines()

story = []
in_code = False
code_lines = []
for line in lines:
    if line.strip().startswith('```'):
        in_code = not in_code
        if not in_code:
            story.append(Preformatted('\n'.join(code_lines), styles['DocCode']))
            code_lines = []
        continue
    if in_code:
        code_lines.append(line)
        continue
    if not line.strip():
        story.append(Spacer(1, 6))
        continue
    heading = re.match(r'^(#{1,6})\s+(.*)', line)
    if heading:
        level = len(heading.group(1))
        text = heading.group(2)
        if level == 1:
            story.append(Paragraph(text, styles['DocHeading1']))
        elif level == 2:
            story.append(Paragraph(text, styles['DocHeading2']))
        else:
            story.append(Paragraph(text, styles['DocHeading3']))
        continue
    if line.strip().startswith('>'):
        story.append(Paragraph(line.lstrip('> ').strip(), styles['DocBlockQuote']))
        continue
    if re.match(r'^[-*]\s+', line):
        content = re.sub(r'^[-*]\s+', '', line)
        story.append(Paragraph(content, styles['DocBullet'], bulletText='•'))
        continue
    if '|' in line and re.match(r'^\s*\|', line):
        story.append(Preformatted(line, styles['DocCode']))
        continue
    story.append(Paragraph(line.replace('&', '&amp;').replace('<', '&lt;').replace('>', '&gt;'), styles['DocBodyText']))

if code_lines:
    story.append(Preformatted('\n'.join(code_lines), styles['DocCode']))

pdf = SimpleDocTemplate(output_file, pagesize=A4, rightMargin=20*mm, leftMargin=20*mm, topMargin=20*mm, bottomMargin=20*mm)
pdf.build(story)
print(f'PDF generado: {output_file}')
