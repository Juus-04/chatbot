<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chatbot Cửa Hàng Quần Áo - FashionHub</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <style>
        :root {
            --primary: #ff6b6b;
            --primary-dark: #ff5252;
            --secondary: #f8f9fa;
            --text-primary: #2c3e50;
            --text-secondary: #7f8c8d;
            --border: #dee2e6;
            --sidebar-bg: #ffffff;
            --chat-bg: #f8f9fa;
            --user-bubble: #ff6b6b;
            --bot-bubble: #e9ecef;
            --shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.1), 0 2px 4px -1px rgba(0, 0, 0, 0.06);
            --product-bg: #fff;
        }

        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Inter', -apple-system, BlinkMacSystemFont, sans-serif;
        }

        body {
            background-color: var(--secondary);
            color: var(--text-primary);
            height: 100vh;
            display: flex;
            overflow: hidden;
        }

        .container {
            display: flex;
            width: 100%;
            height: 100%;
        }

        /* Sidebar */
        .sidebar {
            width: 280px;
            background-color: var(--sidebar-bg);
            border-right: 1px solid var(--border);
            display: flex;
            flex-direction: column;
            padding: 20px;
            overflow-y: auto;
        }

        .logo {
            display: flex;
            align-items: center;
            margin-bottom: 30px;
            padding-bottom: 20px;
            border-bottom: 1px solid var(--border);
        }

        .logo-icon {
            font-size: 28px;
            color: var(--primary);
            margin-right: 12px;
        }

        .logo-text {
            font-size: 20px;
            font-weight: 700;
            color: var(--text-primary);
        }

        .new-chat-btn {
            background-color: var(--primary);
            color: white;
            border: none;
            padding: 12px 16px;
            border-radius: 8px;
            font-weight: 600;
            cursor: pointer;
            display: flex;
            align-items: center;
            justify-content: center;
            margin-bottom: 20px;
            transition: background-color 0.2s;
        }

        .new-chat-btn:hover {
            background-color: var(--primary-dark);
        }

        .new-chat-btn i {
            margin-right: 8px;
        }

        .categories {
            flex: 1;
            overflow-y: auto;
        }

        .category-title {
            font-size: 14px;
            font-weight: 600;
            color: var(--text-secondary);
            margin-bottom: 16px;
            text-transform: uppercase;
            letter-spacing: 0.5px;
        }

        .category-item {
            padding: 12px;
            border-radius: 8px;
            margin-bottom: 8px;
            cursor: pointer;
            display: flex;
            align-items: center;
            transition: background-color 0.2s;
            border: 1px solid transparent;
        }

        .category-item:hover,
        .category-item.active {
            background-color: var(--secondary);
            border-color: var(--primary);
        }

        .category-item i {
            margin-right: 10px;
            color: var(--primary);
            font-size: 16px;
        }

        .chat-history {
            margin-top: 20px;
            border-top: 1px solid var(--border);
            padding-top: 20px;
        }

        .history-title {
            font-size: 14px;
            font-weight: 600;
            color: var(--text-secondary);
            margin-bottom: 12px;
        }

        .history-item {
            padding: 8px 0;
            cursor: pointer;
            font-size: 14px;
            color: var(--text-secondary);
            transition: color 0.2s;
        }

        .history-item:hover {
            color: var(--primary);
        }

        /* Main Chat Area */
        .chat-container {
            flex: 1;
            display: flex;
            flex-direction: column;
            height: 100%;
            position: relative;
        }

        .chat-header {
            padding: 16px 24px;
            border-bottom: 1px solid var(--border);
            display: flex;
            align-items: center;
            background-color: white;
            justify-content: space-between;
        }

        .chat-title {
            font-size: 18px;
            font-weight: 600;
        }

        .header-icon {
            color: var(--primary);
            margin-right: 8px;
        }

        .chat-messages {
            flex: 1;
            padding: 24px;
            overflow-y: auto;
            background-color: var(--chat-bg);
        }

        .welcome-message {
            text-align: center;
            padding: 40px 20px;
            max-width: 700px;
            margin: 0 auto;
        }

        .welcome-title {
            font-size: 32px;
            font-weight: 700;
            margin-bottom: 16px;
            color: var(--primary);
        }

        .welcome-subtitle {
            font-size: 18px;
            color: var(--text-secondary);
            margin-bottom: 32px;
        }

        .suggestions {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(150px, 1fr));
            gap: 16px;
            margin-top: 40px;
        }

        .suggestion-btn {
            background: white;
            border: 2px solid var(--border);
            padding: 16px;
            border-radius: 12px;
            cursor: pointer;
            text-align: center;
            transition: all 0.2s;
            font-weight: 500;
        }

        .suggestion-btn:hover {
            border-color: var(--primary);
            transform: translateY(-2px);
            box-shadow: var(--shadow);
        }

        .suggestion-btn i {
            font-size: 24px;
            color: var(--primary);
            margin-bottom: 8px;
            display: block;
        }

        .message {
            margin-bottom: 24px;
            max-width: 80%;
            display: flex;
        }

        .message.user {
            margin-left: auto;
            flex-direction: row-reverse;
        }

        .avatar {
            width: 38px;
            height: 38px;
            border-radius: 50%;
            background-color: var(--primary);
            display: flex;
            align-items: center;
            justify-content: center;
            color: white;
            font-weight: 600;
            margin: 0 12px;
            flex-shrink: 0;
        }

        .user .avatar {
            background-color: var(--primary);
        }

        .bot .avatar {
            background-color: #6c757d;
        }

        .message-content {
            background: white;
            padding: 16px;
            border-radius: 18px;
            box-shadow: var(--shadow);
            line-height: 1.5;
            max-width: calc(100% - 50px);
        }

        .user .message-content {
            background-color: var(--user-bubble);
            color: white;
            border-bottom-right-radius: 4px;
        }

        .bot .message-content {
            background-color: var(--bot-bubble);
            color: var(--text-primary);
            border-bottom-left-radius: 4px;
        }

        .product-suggestion {
            display: flex;
            gap: 12px;
            margin-top: 12px;
            flex-wrap: wrap;
        }

        .product-item {
            background: var(--product-bg);
            border-radius: 8px;
            padding: 8px;
            box-shadow: var(--shadow);
            cursor: pointer;
            transition: transform 0.2s;
            width: 120px;
            text-align: center;
        }

        .product-item:hover {
            transform: scale(1.05);
        }

        .product-image {
            width: 100%;
            height: 80px;
            background: #f0f0f0;
            border-radius: 4px;
            margin-bottom: 4px;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 24px;
            color: var(--text-secondary);
        }

        .product-name {
            font-size: 12px;
            font-weight: 500;
        }

        .product-price {
            font-size: 11px;
            color: var(--primary);
            font-weight: 600;
        }

        .chat-input-container {
            padding: 20px 24px;
            background-color: white;
            border-top: 1px solid var(--border);
        }

        .input-wrapper {
            display: flex;
            background-color: white;
            border: 1px solid var(--border);
            border-radius: 12px;
            padding: 8px;
            box-shadow: var(--shadow);
        }

        .chat-input {
            flex: 1;
            border: none;
            padding: 12px 16px;
            font-size: 16px;
            resize: none;
            height: 60px;
            outline: none;
        }

        .send-button {
            background-color: var(--primary);
            color: white;
            border: none;
            border-radius: 8px;
            width: 44px;
            height: 44px;
            display: flex;
            align-items: center;
            justify-content: center;
            cursor: pointer;
            align-self: flex-end;
            margin: 8px;
            transition: background-color 0.2s;
        }

        .send-button:hover {
            background-color: var(--primary-dark);
        }

        .send-button:disabled {
            background-color: var(--border);
            cursor: not-allowed;
        }

        .typing-indicator {
            display: flex;
            padding: 16px;
            background-color: var(--bot-bubble);
            border-radius: 18px;
            border-bottom-left-radius: 4px;
            width: fit-content;
            margin-bottom: 24px;
        }

        .typing-dot {
            width: 8px;
            height: 8px;
            background-color: var(--text-secondary);
            border-radius: 50%;
            margin: 0 3px;
            animation: typing 1.4s infinite ease-in-out;
        }

        .typing-dot:nth-child(1) { animation-delay: 0s; }
        .typing-dot:nth-child(2) { animation-delay: 0.2s; }
        .typing-dot:nth-child(3) { animation-delay: 0.4s; }

        @keyframes typing {
            0%, 60%, 100% { transform: translateY(0); }
            30% { transform: translateY(-5px); }
        }

        /* Responsive Design */
        @media (max-width: 768px) {
            .sidebar {
                position: absolute;
                left: -100%;
                z-index: 100;
                height: 100%;
                transition: left 0.3s ease;
            }
            
            .sidebar.active {
                left: 0;
            }
            
            .menu-toggle {
                display: block;
                position: absolute;
                top: 20px;
                left: 20px;
                z-index: 101;
                background: var(--primary);
                color: white;
                border: none;
                border-radius: 8px;
                width: 40px;
                height: 40px;
                display: flex;
                align-items: center;
                justify-content: center;
                cursor: pointer;
            }
            
            .message {
                max-width: 90%;
            }
            
            .suggestions {
                grid-template-columns: 1fr;
            }
        }

        .menu-toggle {
            display: none;
        }
    </style>
</head>
<body>
    <button class="menu-toggle" id="menuToggle">
        <i class="fas fa-bars"></i>
    </button>

    <div class="container">
        <!-- Sidebar -->
        <div class="sidebar" id="sidebar">
            <div class="logo">
                <div class="logo-icon"><i class="fas fa-shopping-bag"></i></div>
                <div class="logo-text">FashionHub Chat</div>
            </div>
            
            <button class="new-chat-btn" id="newChatBtn">
                <i class="fas fa-plus"></i> Chat mới
            </button>
            
            <div class="categories">
                <div class="category-title">Danh mục sản phẩm</div>
                <div class="category-item active" data-category="all">
                    <i class="fas fa-th-large"></i> Tất cả
                </div>
                <div class="category-item" data-category="ao">
                    <i class="fas fa-tshirt"></i> Áo
                </div>
                <div class="category-item" data-category="quan">
                    <i class="fas fa-jeans"></i> Quần
                </div>
                <div class="category-item" data-category="phukien">
                    <i class="fas fa-gem"></i> Phụ kiện
                </div>
            </div>
            
            <div class="chat-history">
                <div class="history-title">Lịch sử chat</div>
                <div class="history-item">Tư vấn áo sơ mi</div>
                <div class="history-item">Gợi ý quần jeans</div>
                <div class="history-item">Kích cỡ váy</div>
            </div>
        </div>
        
        <!-- Main Chat Area -->
        <div class="chat-container">
            <div class="chat-header">
                <i class="fas fa-comments header-icon"></i>
                <div class="chat-title">Hỗ trợ mua sắm FashionHub</div>
            </div>
            
            <div class="chat-messages" id="chatMessages">
                <div class="welcome-message">
                    <h1 class="welcome-title">Chào mừng đến với FashionHub!</h1>
                    <p class="welcome-subtitle">Tôi là chatbot hỗ trợ mua sắm. Hãy hỏi về sản phẩm, kích cỡ, hoặc gợi ý outfit nhé!</p>
                    
                    <div class="suggestions">
                        <button class="suggestion-btn" onclick="suggestCategory('áo')">
                            <i class="fas fa-tshirt"></i>
                            <span>Gợi ý áo</span>
                        </button>
                        <button class="suggestion-btn" onclick="suggestCategory('quần')">
                            <i class="fas fa-jeans"></i>
                            <span>Gợi ý quần</span>
                        </button>
                        <button class="suggestion-btn" onclick="suggestCategory('phụ kiện')">
                            <i class="fas fa-gem"></i>
                            <span>Phụ kiện hot</span>
                        </button>
                        <button class="suggestion-btn" onclick="suggestCategory('outfit')">
                            <i class="fas fa-users"></i>
                            <span>Gợi ý outfit</span>
                        </button>
                    </div>
                </div>
            </div>
            
            <div class="chat-input-container">
                <div class="input-wrapper">
                    <textarea class="chat-input" id="messageInput" placeholder="Hỏi tôi về sản phẩm quần áo..." rows="1"></textarea>
                    <button class="send-button" id="sendButton" disabled>
                        <i class="fas fa-paper-plane"></i>
                    </button>
                </div>
            </div>
        </div>
    </div>

    <script>
        document.addEventListener('DOMContentLoaded', function() {
            const chatMessages = document.getElementById('chatMessages');
            const messageInput = document.getElementById('messageInput');
            const sendButton = document.getElementById('sendButton');
            const newChatBtn = document.getElementById('newChatBtn');
            const menuToggle = document.getElementById('menuToggle');
            const sidebar = document.getElementById('sidebar');
            
            // Auto-resize textarea
            messageInput.addEventListener('input', function() {
                this.style.height = 'auto';
                this.style.height = (this.scrollHeight) + 'px';
                sendButton.disabled = this.value.trim() === '';
            });
            
            // Send message on button click
            sendButton.addEventListener('click', sendMessage);
            
            // Send on Enter (Shift+Enter for new line)
            messageInput.addEventListener('keydown', function(e) {
                if (e.key === 'Enter' && !e.shiftKey) {
                    e.preventDefault();
                    sendMessage();
                }
            });
            
            // New chat
            newChatBtn.addEventListener('click', resetChat);
            
            // Mobile menu
            menuToggle.addEventListener('click', function() {
                sidebar.classList.toggle('active');
            });
            
            // Category items
            document.querySelectorAll('.category-item').forEach(item => {
                item.addEventListener('click', function() {