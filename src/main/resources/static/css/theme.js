// =================================================================
// テーマ切り替え JavaScript ロジック
// 複数のテーマスタイルシート（ID: xxx-theme）を排他的に切り替えます。
// =================================================================

//---------------------------------------------------
//　デザイン変更ボタンを隠すための処理

document.getElementById('toggleButton').addEventListener('click', function() {
  const content = document.getElementById('content');
  if (content.style.display === 'none') {
    content.style.display = 'block'; // 表示する
  } else {
    content.style.display = 'none'; // 非表示にする
  }
});
//----------------------------------------------------

// ------------------------------------
// 1. 定数とDOM要素の定義
// ------------------------------------

// 切り替え対象となるCSSファイルを示すクラス名と対応するbodyクラスのリスト
const THEME_CLASSES = ['main', 'green', 'pink','gray','blue','flower1','crown','vintage'];

// すべてのテーマスタイルシート要素をまとめて取得 (HTMLで class="theme-style" が必要)
const themeStyles = document.querySelectorAll('.theme-style');

// body要素
const body = document.body;

// ------------------------------------
// 2. メイン機能：テーマを有効化する関数
// ------------------------------------

/**
 * すべてのスタイルシートを無効にし、指定されたIDのスタイルシートとbodyクラスを有効化する関数。
 * 排他的な切り替えを実現します。
 * * @param {string} themeId - 有効化したい <link> 要素のID (例: 'green-theme')
 * @param {string} bodyClass - bodyタグに設定したいテーマクラス名 (例: 'green')
 */
function activateTheme(themeId, bodyClass) {
    // 1. スタイルシートの切り替え
    // すべてのスタイルシートを無効化
    themeStyles.forEach(style => {
        style.disabled = true;
    });

    // 指定されたIDのスタイルシートを有効化
    const targetStyle = document.getElementById(themeId);
    if (targetStyle) {
        targetStyle.disabled = false;
    }

    // 2. bodyクラスの切り替え (テーマクラスのみを安全に入れ替える)
    
    // 現在のテーマクラスを全て削除する
    THEME_CLASSES.forEach(cls => {
        body.classList.remove(cls);
    });
    
    // 新しいテーマクラスを追加する
    body.classList.add(bodyClass);
}

// ------------------------------------
// 3. イベントリスナーの設定
// ------------------------------------

// DOMの読み込みが完了したらイベントリスナーを設定
document.addEventListener('DOMContentLoaded', () => {
    
    // ボタン要素を取得
    const mainButton = document.getElementById('toggle-main');
    const greenButton = document.getElementById('toggle-green');
    const pinkButton = document.getElementById('toggle-pink');
	const grayButton = document.getElementById('toggle-gray');
	const blueButton = document.getElementById('toggle-blue');
	const flower1Button = document.getElementById('toggle-flower1');
	const crownButton = document.getElementById('toggle-crown');
	const vintageButton = document.getElementById('toggle-vintage');
    
    // 初期テーマの設定
    // ページロード時、pinkテーマを有効にし、bodyに'pink'クラスを設定する
    activateTheme('main-theme', 'main'); 
	
    
    // 各ボタンにイベントリスナーを設定
    if (mainButton) {
        mainButton.addEventListener('click', () => {
            activateTheme('main-theme', 'main');
        });
    }

    if (greenButton) {
        greenButton.addEventListener('click', () => {
            activateTheme('green-theme', 'green');
        });
    }

    if (pinkButton) {
        pinkButton.addEventListener('click', () => {
            activateTheme('pink-theme', 'pink');
        });
    }
	
	if (grayButton) {
	    grayButton.addEventListener('click', () => {
	        activateTheme('gray-theme', 'gray');
	    });
	}
	
	if (blueButton) {
	    blueButton.addEventListener('click', () => {
	        activateTheme('blue-theme', 'blue');
	    });
	}
	if (flower1Button) {
	    flower1Button.addEventListener('click', () => {
	        activateTheme('flower1-theme', 'blue');
	    });
	}
	if (crownButton) {
	    crownButton.addEventListener('click', () => {
	        activateTheme('crown-theme', 'blue');
	    });
	}
	if (vintageButton) {
	    vintageButton.addEventListener('click', () => {
	        activateTheme('vintage-theme', 'blue');
	    });
	}
});