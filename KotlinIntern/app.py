from flask import Flask, jsonify

app = Flask(__name__)

# Загрузим JSON из файла при старте
with open('courses.json', 'r', encoding='utf-8') as f:
    courses_data = f.read()

@app.route('/courses', methods=['GET'])
def get_courses():
    return courses_data, 200, {'Content-Type': 'application/json'}

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000)
