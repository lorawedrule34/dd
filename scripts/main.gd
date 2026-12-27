extends Node2D

const BG := Color("#101116")
const WALL := Color("#24232a")
const WALL_LIGHT := Color("#34313a")
const GOLD := Color("#d5b36c")
const RED := Color("#8e2735")
const CREAM := Color("#e8dfca")

var enter_button: Button
var status_label: Label

func _ready() -> void:
	_build_interface()
	queue_redraw()

func _build_interface() -> void:
	var layer := CanvasLayer.new()
	add_child(layer)

	var root := Control.new()
	root.set_anchors_and_offsets_preset(Control.PRESET_FULL_RECT)
	layer.add_child(root)

	var title := Label.new()
	title.text = "WHITE CASINO"
	title.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	title.add_theme_font_size_override("font_size", 42)
	title.add_theme_color_override("font_color", GOLD)
	title.anchor_left = 0.15
	title.anchor_right = 0.85
	title.anchor_top = 0.12
	title.anchor_bottom = 0.25
	root.add_child(title)

	var subtitle := Label.new()
	subtitle.text = "THE HOUSE IS ALWAYS WATCHING"
	subtitle.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	subtitle.add_theme_font_size_override("font_size", 13)
	subtitle.add_theme_color_override("font_color", CREAM)
	subtitle.anchor_left = 0.15
	subtitle.anchor_right = 0.85
	subtitle.anchor_top = 0.25
	subtitle.anchor_bottom = 0.32
	root.add_child(subtitle)

	enter_button = Button.new()
	enter_button.text = "ВОЙТИ"
	enter_button.anchor_left = 0.38
	enter_button.anchor_right = 0.62
	enter_button.anchor_top = 0.76
	enter_button.anchor_bottom = 0.88
	enter_button.add_theme_font_size_override("font_size", 20)
	enter_button.add_theme_color_override("font_color", BG)
	enter_button.add_theme_stylebox_override("normal", _button_style(GOLD))
	enter_button.add_theme_stylebox_override("hover", _button_style(CREAM))
	enter_button.add_theme_stylebox_override("pressed", _button_style(RED))
	enter_button.pressed.connect(_on_enter_pressed)
	root.add_child(enter_button)

	status_label = Label.new()
	status_label.text = "ПЕРВЫЙ ПРОТОТИП · РАЗРАБОТКА НАЧАЛАСЬ"
	status_label.horizontal_alignment = HORIZONTAL_ALIGNMENT_CENTER
	status_label.add_theme_font_size_override("font_size", 10)
	status_label.add_theme_color_override("font_color", Color("#88858b"))
	status_label.anchor_left = 0.1
	status_label.anchor_right = 0.9
	status_label.anchor_top = 0.91
	status_label.anchor_bottom = 0.98
	root.add_child(status_label)

func _button_style(color: Color) -> StyleBoxFlat:
	var style := StyleBoxFlat.new()
	style.bg_color = color
	style.corner_radius_top_left = 5
	style.corner_radius_top_right = 5
	style.corner_radius_bottom_left = 5
	style.corner_radius_bottom_right = 5
	style.content_margin_left = 22
	style.content_margin_right = 22
	return style

func _on_enter_pressed() -> void:
	status_label.text = "ВХОД ПОКА ЗАКРЫТ · СЛЕДУЮЩИЙ ЭТАП: ИНТЕРЬЕР КАЗИНО"

func _draw() -> void:
	var size := get_viewport_rect().size
	draw_rect(Rect2(Vector2.ZERO, size), BG)

	# Distant city glow.
	draw_rect(Rect2(Vector2(0, 360), Vector2(size.x, 180)), Color("#17171d"))
	for i in range(13):
		var x := float(i) * 82.0 - 20.0
		var h := 45.0 + float((i * 37) % 95)
		draw_rect(Rect2(Vector2(x, 360.0 - h), Vector2(48, h)), Color("#1d1d25"))

	# Red carpet and broad entrance steps.
	draw_colored_polygon(PackedVector2Array([
		Vector2(350, 540), Vector2(610, 540), Vector2(555, 355), Vector2(405, 355)
	]), Color("#4b1722"))
	draw_line(Vector2(350, 505), Vector2(610, 505), GOLD, 2.0)
	draw_line(Vector2(365, 460), Vector2(595, 460), Color("#a77d52"), 1.0)

	# Casino facade.
	draw_rect(Rect2(Vector2(245, 220), Vector2(470, 190)), WALL)
	draw_rect(Rect2(Vector2(265, 240), Vector2(430, 150)), WALL_LIGHT)
	draw_rect(Rect2(Vector2(285, 260), Vector2(390, 130)), Color("#17171d"))

	# Tall double doors.
	draw_rect(Rect2(Vector2(375, 270), Vector2(100, 140)), Color("#3c2630"))
	draw_rect(Rect2(Vector2(485, 270), Vector2(100, 140)), Color("#3c2630"))
	draw_rect(Rect2(Vector2(382, 277), Vector2(86, 126)), Color("#211d25"))
	draw_rect(Rect2(Vector2(492, 277), Vector2(86, 126)), Color("#211d25"))
	draw_circle(Vector2(458, 344), 4, GOLD)
	draw_circle(Vector2(502, 344), 4, GOLD)

	# Marquee.
	draw_rect(Rect2(Vector2(330, 185), Vector2(300, 45)), Color("#17171d"), false, 3.0)
	draw_string(ThemeDB.fallback_font, Vector2(380, 215), "WHITE CASINO", HORIZONTAL_ALIGNMENT_LEFT, -1, 23, GOLD)

	# Two silent doormen, deliberately stylized as silhouettes.
	_draw_guard(Vector2(330, 340))
	_draw_guard(Vector2(630, 340))

	# Foreground floor.
	draw_line(Vector2(0, 520), Vector2(size.x, 520), Color("#39333a"), 2.0)

func _draw_guard(center: Vector2) -> void:
	draw_rect(Rect2(center + Vector2(-13, -57), Vector2(26, 42)), Color("#111216"))
	draw_circle(center + Vector2(0, -70), 13, Color("#6a4637"))
	draw_rect(Rect2(center + Vector2(-17, -29), Vector2(34, 57)), Color("#08090d"))
	draw_rect(Rect2(center + Vector2(-4, -26), Vector2(8, 48)), GOLD)
	draw_line(center + Vector2(-9, 28), center + Vector2(-12, 62), Color("#08090d"), 8.0)
	draw_line(center + Vector2(9, 28), center + Vector2(12, 62), Color("#08090d"), 8.0)
	draw_rect(Rect2(center + Vector2(-15, -79), Vector2(30, 5)), Color("#050609"))
	draw_rect(Rect2(center + Vector2(-12, -74), Vector2(24, 5)), Color("#050609"))
