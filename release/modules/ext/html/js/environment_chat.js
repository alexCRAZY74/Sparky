(function (window, jQuery, crazy74, App) {

jQuery.fn.chatAddToolButton = function(btnType, clickFn){
	var button = $('<button>',{type: 'button'}).appendTo(this);
	if (btnType == 'copy') {
		button.html('<span class="mif-files-empty"></span>');
	}
	if (btnType == 'apply-edit') {
		button.html('<span class="mif-download"></span>');
	}
	if (btnType == 'save_session') {
		button.html('<span class="mif-floppy-disk"></span>');
	}
	if (btnType == 'open-file') {
		button.html('<span class="mif-folder-open"></span>');
	}
	if (btnType == 'btn_ok') {
		button.html('<span class="fa fa-check"></span>');
	}
	if (btnType == 'btn_cancel') {
		button.html('<span class="fa fa-times"></span>');
	}
	if (btnType == 'btn_remove') {
		button.html('<span class="fa fa-times"></span>');
	}
	if (btnType == 'btn_enter_manually') {
		button.html('<span class="fa fa-pencil"></span>');
	}
	button.attr('title', App.label('button',btnType));
	if (typeof(clickFn) == 'function') {
		button.on('click', clickFn);
	}
  const activatorSender = window?.Backend?.setMeActive;
  if (typeof(activatorSender) == 'function') {
		button.on('click', activatorSender);
  }
	return button;
};

jQuery.fn.chatFileSelect = function(filesHandler) {
  const SelectDialog = function(button, handler){
    
    this.button = button;
    this.handler = handler;
    this.file = false;
    
    this.prompt = async () => {};
    this.select = () => {};
    
    (this.MakeDialog = () => {
      const input = $('<input>', {
        readonly: true, 
        placeholder: App.label('modal_attach','input_placeholder'),
        class: 'form-control'
      });
      const setValue = (value) => {
        this.file = value;
        input.val(value);
        //console.log(this);
      };
      const makeContent = () => {
        const updateURI = window?.Env?.updateURI;
        const selectFile = window?.Backend?.selectFile;
        const div = $('<div>',{class: 'form-group'});
        $('<label>').text(App.label('modal_attach','input_label')).appendTo(div);
        const group = $('<div>',{class: 'control-group'}).appendTo(div);
        input.appendTo(group);
        if ( typeof(updateURI) == 'function' ) {
          group.chatAddToolButton('btn_enter_manually', async () => {
            let result = await prompt(App.label('modal_attach','input_label'));
            if (typeof(result) == 'string') {
              result = result.trim();
              if (result.length > 0) {
                setValue(updateURI(result));
              }
            }
          }).addClass('speed-button');
        }
        if ( typeof(selectFile) == 'function' ) {
          group.chatAddToolButton('open-file', () => {
            App.selectFile((result)=>{
              setValue(result);
            });
          }).addClass('speed-button');
        }
        return div;
      };
      const win = $.csl74Window({
        icon: 'mif-file-code',
        title: App.label('modal_attach','title'),
				content: makeContent(),
				destroyOnClose: true,
        position: [[
					{
						my: 'right bottom',
						at: 'right top',
						of: this.button
					}
				], {collision: 'flipfit', within: window}]
			});
			const $footer = $('<div>', {class: 'csl-dialog-footer'}).insertAfter(win.$content);
			$footer.chatAddToolButton('btn_cancel', () => win.close());
			$footer.chatAddToolButton('btn_ok', () => {
        this.handler.addFile(this.file);
        win.close();
      });
      win.$frame.addClass('modal-attach');
      win.realign();
      console.info(this);
      console.log(win);
    })();
    
  };
  $(this).on('click', async function(e){
    e.preventDefault();
    new SelectDialog($(this), filesHandler);
    const activatorSender = window?.Backend?.setMeActive;
    if (typeof(activatorSender) == 'function') {
      activatorSender.call(window.Backend);
    }
  });
};

const Dialogs = {
	alert(message, title) {
		return new Promise((resolve) => {
			const winTitle = title || App.label('modal_alert_title');
			const win = $.csl74Window({
				icon: 'fa fa-exclamation-triangle',
				title: winTitle,
				content: message,
				destroyOnClose: true,
				onClose: () => resolve()
			});
			const $footer = $('<div>', {class: 'csl-dialog-footer'}).insertAfter(win.$content);
			$footer.chatAddToolButton('btn_ok', () => win.close());
		});
	},

	confirm(message, title) {
		return new Promise((resolve) => {
			let isConfirmed = false;
			const winTitle = title || App.label('modal_confirm_title');
			const win = $.csl74Window({
				icon: 'fa fa-question-circle',
				title: winTitle,
				content: message,
				destroyOnClose: true,
				onClose: () => resolve(isConfirmed)
			});
			const $footer = $('<div>', {class: 'csl-dialog-footer'}).insertAfter(win.$content);
			$footer.chatAddToolButton('btn_cancel', () => win.close());
			$footer.chatAddToolButton('btn_ok', () => {
				isConfirmed = true;
				win.close();
			});
		});
	},

	prompt(message, defaultValue = '', title) {
		return new Promise((resolve) => {
			let resultValue = null;
			const winTitle = title || App.label('modal_prompt_title');

			const $body = $('<div>', {class: 'form-group'})
							.append($('<div>', {class: 'csl-dialog-text', text: message}));

			const $input = $('<input>', {
				type: 'text',
				class: 'csl-dialog-input',
				value: defaultValue
			}).appendTo($body);

			const win = $.csl74Window({
        customClass: 'csl74-prompt',
				icon: 'fa fa-pencil',
				title: winTitle,
				content: $body,
				destroyOnClose: true,
				onClose: () => resolve(resultValue)
			});

			const $footer = $('<div>', {class: 'csl-dialog-footer'}).insertAfter(win.$content);
			$footer.chatAddToolButton('btn_cancel', () => win.close());
			$footer.chatAddToolButton('btn_ok', () => {
				resultValue = $input.val();
				win.close();
			});

			setTimeout(() => $input.focus().select(), 50);
			$input.on('keydown', (e) => {
				if (e.key === 'Enter') {
					resultValue = $input.val();
					win.close();
				}
			});
		});
	}
};

window.alert = function(...args){
  async function doIt(){
    const result = await Dialogs.alert(...args);
    return result;
  }
  const result = doIt();
  return result;
};
window.confirm = async function(...args){
  const result = await Dialogs.confirm(...args);
  return result;
};
window.prompt = async function(...args){
  const result = await Dialogs.prompt(...args);
  return result;
};

})(typeof window !== 'undefined' ? window : this, jQuery, crazy74, App);