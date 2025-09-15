$(function() {
	var isDragOver = false;
	
	var files = [];
	var filesContainers = [];
	var currentFileName;

	var uploadQueue = [];
	var currentQueueIndex = 0;
	var isUploading = false;
	var getProgressReties = 0;
	
	var html5Uploader = null;
	var items = {};
	var lastSelectorFolderView = null;
	var currentFileIndex =0;
	function initPageStrings() {//中英文偶尔刷新会，STRINGS is not defined
	    if(typeof STRINGS === 'undefined') return;
		document.title = STRINGS.WIFI_TRANS_TITLE;
		$('#logo .wifi').text(STRINGS.WIFI_TRANS_TITLE);
		$('.content_title').text(STRINGS.FILES_ON_DEVICE);
		$('.table_header .filename').text(STRINGS.FILENAME);
		$('.table_header .size').text(STRINGS.FILE_SIZE);
		$('.table_header .operate').text(STRINGS.FILE_OPER);
	}
    function switchFolder(_event){
        if(lastSelectorFolderView != null){
            $("#folder_sel").remove()
        }
        var $node =  $(_event.currentTarget);
        var row = $('<div class="tab_sel" id="folder_sel"></div>');
        $node.append(row);
        lastSelectorFolderView = $node;
        currentFileIndex = parseInt($node.attr("positionindex"));
        $.cookie("fileindex",currentFileIndex,{expires: 7});
//        refreshFileList()
        for (var i = 0; i < filesContainers.length;i++) {
            const rowFileContain = filesContainers[i]
            if(currentFileIndex ==i){
                rowFileContain.attr("hidden",false)
            }else{
                rowFileContain.attr("hidden",true)
            }
        }
        //todo 只需要切换div
    }
    function getCurrentFilesContainer(){
        return filesContainers[currentFileIndex]
    }
	function deleteBook(_event) {
		if (!confirm(STRINGS.CONFIRM_DELETE_BOOK)) {
			return;
		}
		var $node =  $(_event.currentTarget);
		var fileName = $node.parent().siblings(':first').text();
		var folderObject = files[currentFileIndex];
		var deleteUrl = "files/" + encodeURI(folderObject.id+"/"+fileName);
		var fileInfoContainer = $node.parent().parent();
		fileInfoContainer.css({ 'color':'#fff', 'background-color': '#cb4638' });
		fileInfoContainer.find('.trash').removeClass('trash').unbind();
		fileInfoContainer.find('.download').removeClass('download').unbind();
		$.post(deleteUrl, { '_method' : 'delete' }, function() {
			setTimeout(function() { 
				fileInfoContainer.slideUp('fast', function() {
					fileInfoContainer.remove();
				});
			}, 300);
		});
	}
	
	function downloadBook(_event) {
		var $node =  $(_event.currentTarget);
		var fileName = $node.parent().siblings(':first').text();
        var folderObject = files[currentFileIndex];
		var url = "files/" + encodeURI(folderObject.id+"/"+fileName);
		window.location = url;
	}

	function loadFileList() {
		var now = new Date();
		var url = "files?";
		$.getJSON(url + now.getTime(), function(data) {
			files = data;
			fillFilesContainer();
			//$(".download").click(downloadBook);
			//$(".trash").click(deleteBook);
		});
	}

	function fillFilesContainer() {
        var fileTypeContainer = $("#right .table_file_type")
        fileTypeContainer.empty();
        var folderList = files;
        var selectFolderIndex = currentFileIndex;
        $("#right").find('.files').remove();
        if(folderList != undefined) {
            for (var i = 0; i < folderList.length;i++) {
                var folderObject = folderList[i];
                var row = $('<div class="file_type_tab" positionIndex="'+i+'">'+folderObject.describe+'</div>');
                if(i == selectFolderIndex){
                    var selRow = $('<div class="tab_sel" id="folder_sel" ></div>');
                    row.append(selRow);
                    lastSelectorFolderView = row;
                }
                fileTypeContainer.append(row);
                //添加对应的文件列表容器
                var rowFileContain = $('<div class="files" id ="'+folderObject.id+'"></div>')
                rowFileContain.empty();
                if(folderObject != undefined){
                    var fileList = folderObject.fileList
                    for (var j = 0; j < fileList.length;j++) {
                        var rowFileInfo = (j%2)==0?$('<div class="files_item files_item_style1"></div>'):$('<div class="files_item files_item_style2"></div>');
                        var fileInfo = fileList[j]
                        rowFileInfo.append('<div class="filename1 column text_white" filename="' + escape(fileInfo.name) + '">' + fileInfo.name +'</div>');
                        rowFileInfo.append('<div class="size column text_white">' + fileInfo.size + '</div>');
                        rowFileInfo.append('<div class="operate1 column "><div class="download_btn"></div><div class="delete_btn"></div></div>');
                        rowFileContain.append(rowFileInfo);
                    }
                }
                if(i != selectFolderIndex){
                    rowFileContain.attr("hidden",true)
                }
                $("#right").append(rowFileContain);
                filesContainers.push(rowFileContain);
            }
        }
		var height = $(window).height() - $("#right .content_title").height() - $("#right .table_header").height();

//		var filesContainer = $("#right .files");
//		filesContainer.empty();
//		filesContainer.height(height);
//		var rowsCount = Math.floor(height / 40);
	
//		for (var i = 0; i < files.length;i ++) {
//			var row = $('<div class="file"></div>');
//			var fileInfo = files[i];
//			row.append('<div class="column filename" filename="' + escape(fileInfo.name) + '">' + fileInfo.name +'</div>');
//			row.append('<div class="column size">' + fileInfo.size + '</div>');
//			row.append('<div class="column download" title="'+STRINGS.DOWNLOAD_FILE+'"></div>');
//			row.append('<div class="column trash" title="'+STRINGS.DELETE_FILE+'"></div>');
//			filesContainer.append(row);
//		}
//	    refreshFileList()
		return height;
	}

    function refreshFileList() {
        var filesContainer = $("#right .files");
        filesContainer.empty();
    	var folderObject = files[currentFileIndex];
    	if(folderObject != undefined){
    	    var fileList = folderObject.fileList
            for (var i = 0; i < fileList.length;i++) {
    	        var row = (i%2)==0?$('<div class="files_item files_item_style1"></div>'):$('<div class="files_item files_item_style2"></div>');
    	        var fileInfo = fileList[i]
    	        row.append('<div class="filename1 column text_white" filename="' + escape(fileInfo.name) + '">' + fileInfo.name +'</div>');
                row.append('<div class="size column text_white">' + fileInfo.size + '</div>');
                row.append('<div class="operate1 column "><div class="download_btn"></div><div class="delete_btn"></div></div>');
    	        filesContainer.append(row);
            }
    	}
    }

	function getUploadProgress() {
		var time = new Date().getTime();
		var url = 'progress/' + encodeURI(currentFileName) + '?' + time;
		$.getJSON(url, function(data) {
			if (!data) {
				getProgressReties ++
				if (getProgressReties < 5) {
					setTimeout(getUploadProgress, 500);
					return;
				} else {
					alert(STRINGS.USE_ONE_BROWSER);
				}
			}
			
			getProgressReties = 0;
			var ele = $("#right .file [filename='" + escape(data.fileName) + "']")
			var eleSize = ele.next()
			eleSize.text(data.size);
			var elePrecent = eleSize.next()
			elePrecent.text(Math.round(data.progress * 100) + "%");
			var eleProgress = ele.prev();
			eleProgress.animate({ width:Math.round(483 * data.progress) }, 280);
		
			if (data.progress < 1) {
				setTimeout(getUploadProgress, 300);
			} else {
				elePrecent.text('');
			}
		});
	}

	function startAjaxUpload() {
		if (isUploading || currentQueueIndex >= uploadQueue.length) {
			return;
		}
		
		isUploading = true;
		var eleFile = $(uploadQueue[currentQueueIndex]);
		var eleFileId = eleFile.attr('id');
		var fileName = eleFile.val();
		var arr = fileName.split("\\");
		fileName = arr[arr.length - 1];
		
		currentQueueIndex ++;
		
		var row = $("#right .file [filename='" + escape(fileName) + "']").parent();
		$.ajaxFileUpload({
			url:'files',
			data:{"fileName":encodeURI(fileName)},
			secureuri:false,
			fileElementId:eleFileId,
			dataType: 'text',
			success: function (data, status) {
				row.removeClass('progress_wrapper');
				row.find('.progress').remove();
				row.find('.precent').text('').remove();
				$('<div class="column download" title="'+STRINGS.DOWNLOAD_FILE+'"></div>')
					//.click(downloadBook)
					.appendTo(row);
				$('<div class="column trash" title="'+STRINGS.DELETE_FILE+'"></div>')
					//.click(deleteBook)
					.appendTo(row);
				isUploading = false;
				
				//IE的诡异情况
				row.find('.download').text('');
				startAjaxUpload();
			},
			error: function (data, status, e) {
				isUploading = false;
				alert(STRINGS.UPLOAD_FAILED);
				row.remove();
				startAjaxUpload();
			}
		});
	
		currentFileName = fileName;
		setTimeout(getUploadProgress, 300);
	}
	
	function checkFileName(fileName) {
		if (!fileName || !fileName.toLowerCase().match('(apk)$')) {
			//return STRINGS.UNSUPPORTED_FILE_TYPE;
		}
		
		var arr = fileName.split("\\");
		fileName = arr[arr.length - 1];
		
		var hasFile = false;
		var existFile = $("#right .files_item [filename='" + escape(fileName) + "']");
		if (existFile.length > 0) {
            $(this).val("");
			if (existFile.hasClass('progress_wrapper')) {
				return STRINGS.FILE_IN_QUEUE;
			} else {
				return STRINGS.FILE_EXISTS;
			}
		}
		return null;
	}
	
	function uploadFiles(fileArray) {
		var uploader = getHtml5Uploader();
		var folderObject = files[currentFileIndex];
		uploader.options.url = 'upload/'+folderObject.id
		if (fileArray.length == 1) {
			var msg = checkFileName(fileArray[0].name || fileArray[0].fileName);
			if (msg) {
				alert(msg);
				return;
			}
			uploader.add(fileArray[0]);
			return;
		}
		
		var totalFiles = fileArray.length;
		var actualFiles = 0;
        for (var i = 0; i < fileArray.length; ++i) {
			if (!checkFileName(fileArray[i].name || fileArray[i].fileName)) {
				uploader.add(fileArray[i]);
				actualFiles ++;
			}
        }
		if (totalFiles != actualFiles) {
			var msg = STRINGS.YOU_CHOOSE + totalFiles + STRINGS.CHOSEN_FILE_COUNT + actualFiles + STRINGS.VALID_CHOSEN_FILE_COUNT;
			alert(msg);
		}
	}

	function bindAjaxUpload(fileSelector) {
		$(fileSelector).unbind();
		$(fileSelector).change(function() {
			if (this.files) {
				uploadFiles(this.files);
				//优先使用HTML5上传方式
				return;
			}
			var fileName = $(this).val();
			//alert(fileName);
            
			var msg = checkFileName(fileName);
			if (msg) {
				alert(msg);
				return;
			}
                               
            var arr = fileName.split("\\");
            fileName = arr[arr.length - 1];

			var row = $('<div class="files_item progress_wrapper"></div>');
			row.append('<div class="progress"></div>');
            row.append('<div class="filename1 column text_white" filename="' + escape(fileName) + '">' + fileName +'</div>');
            row.append('<div class="size column text_white"> - </div>');
//            row.append('<div class="operate1 column "><div class="download_btn"></div><div class="delete_btn"></div></div>');
            row.append('<div class="column precent">0%</div>');
            filesContainer.append(row);
//			var row = $('<div class="file progress_wrapper"></div>');
//			row.append('<div class="progress"></div>');
//			row.append('<div class="column filename" filename="' + escape(fileName) + '">' + fileName +'</div>');
//			row.append('<div class="column size"> - </div>');
//			row.append('<div class="column precent">0%</div>');
//			$("#right .files").prepend(row);
			
			uploadQueue.push(fileSelector);
			$(fileSelector).css({ top: '-9999px', left: '-9999px' });
			$('.file_upload_warper').append('<input type="file" name="newfile" value="" id="newfile_' + uploadQueue.length + '" class="file_upload" />');
			bindAjaxUpload('#newfile_' + uploadQueue.length);
			startAjaxUpload();
		});
		
//		if (typeof(Worker) !== "undefined") {
//			$(fileSelector)
//				.mouseover(function() { $('#upload_button').removeClass('normal').addClass('pressed'); })
//				.mouseout(function() { $('#upload_button').removeClass('pressed').addClass('normal'); })
//				.mousedown(function() { $('#upload_button').removeClass('normal').addClass('pressed'); })
//				.mouseup(function() { $('#upload_button').removeClass('pressed').addClass('normal'); });
//		} else {
//			$(fileSelector)
//				.mouseover(function() { $('#upload_button').css('background-image', 'url("images/select_file1_rollover.jpg")'); })
//				.mouseout(function() { $('#upload_button').css('background-image', 'url("images/select_file1.jpg")'); })
//				.mousedown(function() { $('#upload_button').css('background-image', 'url("images/select_file1_pressed.jpg")'); })
//				.mouseup(function() { $('#upload_button').css('background-image', 'url("images/select_file1.jpg")'); });
//		}
	}
	
	function formatFileSize(value) {
	    var multiplyFactor = 0;
	    var tokens = ["bytes","KB","MB","GB","TB"];
    
	    while (value > 1024) {
	        value /= 1024;
	        multiplyFactor++;
	    }
    
	    return value.toFixed(1) + " " + tokens[multiplyFactor];
	}
    
    function cancelUpload() {
        var uploader = getHtml5Uploader();
        var parentView = $(this).parent().parent();
        var view = parentView.find('.filename1');
        var fileName = view.attr('filename');
        if (fileName) {
            item = items[fileName];
            if (item) {
                uploader.abort(item);
            }
        }
    }
	
	function getHtml5Uploader() {
		if (!html5Uploader) {
			html5Uploader = new bitcandies.FileUploader({
				url: 'upload',
				maxconnections: 1,
				fieldname: 'newfile',
                enqueued: function (item) {
					var fileName = item.getFilename();
                    items[escape(fileName)] = item;
					var size = item.getSize();
					var row = $('<div class="files_item progress_wrapper"></div>');
                    row.append('<div class="progress"></div>');
                    row.append('<div class="filename1 column text_white" filename="' + escape(fileName) + '">' + fileName +'</div>');
                    row.append('<div class="size column text_white">' + formatFileSize(size) +'</div>');
                    //            row.append('<div class="operate1 column "><div class="download_btn"></div><div class="delete_btn"></div></div>');
                    var operateRow =  $('<div class="operate1 column "></div>');
                    operateRow.append('<div class="column precent">0%</div>');
                    $('<div class="column trash_white" title="'+STRINGS.CANCEL+'"></div>')
                        .click(cancelUpload)
                        .appendTo(operateRow);
                    operateRow.appendTo(row)
                    getCurrentFilesContainer().prepend(row);
//                    $("#right .files").prepend(row);
//					var row = $('<div class="file progress_wrapper"></div>');
//					row.append('<div class="progress"></div>');
//					row.append('<div class="column filename" filename="' + escape(fileName) + '">' + fileName +'</div>');
//					row.append('<div class="column size">' + formatFileSize(size) +'</div>');
//					row.append('<div class="column precent">0%</div>');
//                    $('<div class="column trash_white" title="'+STRINGS.CANCEL+'"></div>')
//                        .click(cancelUpload)
//                        .appendTo(row);
//					$("#right .files").prepend(row);
                },
                progress: function (item, loaded, total) {
					var fileName = item.getFilename();
					var progress = loaded / total;
					
					var ele = $("#right .files_item [filename='" + escape(fileName) + "']")
                    var eleOperate = ele.next().next();
					var elePrecent =eleOperate.find('.precent');
					elePrecent.text(Math.round(progress * 100) + "%");
					var eleProgress = ele.prev();
					eleProgress.width(702 * progress);
                },
                success: function (item) {
					var fileName = item.getFilename();
					var row = $("#right .files_item [filename='" + escape(fileName) + "']").parent();
					
					row.removeClass('progress_wrapper');
					row.find('.progress').remove();
					row.find('.precent').text('').remove();
                    row.find('.trash_white').remove();
                    row.find('.operate1 ').remove();
//					$('<div class="column download" title="'+STRINGS.DOWNLOAD_FILE+'"></div>')
//						//.click(downloadBook)
//						.appendTo(row);
//					$('<div class="column trash" title="'+STRINGS.DELETE_FILE+'"></div>')
//						//.click(deleteBook)
//						.appendTo(row);
                    row.append('<div class="operate1 column "><div class="download_btn"></div><div class="delete_btn"></div></div>');
                },
                error: function (item) {
					var fileName = item.getFilename();
					var row = $("#right .files_item [filename='" + escape(fileName) + "']").parent();
					row.remove();
                },
                aborted: function (item) {
                    var fileName = item.getFilename();
					var row = $("#right .files_item [filename='" + escape(fileName) + "']").parent();
					row.remove();
                }
			});
		}
		return html5Uploader;
	}
	
    function handleDragOver(evt) {
        evt.stopPropagation();
        evt.preventDefault();
		if (!isDragOver) {
            $(this).removeClass('normal').addClass('active');
			isDragOver = true;
		}
    }
	
    function handleDragLeave(evt) {
        evt.stopPropagation();
        evt.preventDefault();
		
		$(this).removeClass('active').addClass('normal');
		isDragOver = false;
    }
	
    function handleDrop(evt) {
        evt.stopPropagation();
        evt.preventDefault();
		var uploader = getHtml5Uploader();
		
		$(this).removeClass('active').addClass('normal');
		isDragOver = false;
		
		if (evt.dataTransfer && evt.dataTransfer.files) {
			uploadFiles(evt.dataTransfer.files);
		}
    }
	
	function dragUpload() {
        var dropArea = document.getElementById('drag_area');
		if (dropArea && dropArea.addEventListener) {
	        dropArea.addEventListener('dragover', handleDragOver, false);
			dropArea.addEventListener('dragleave', handleDragLeave, false);
	        dropArea.addEventListener('drop', handleDrop, false);
		}
	}
	
	function showHtml5View() {
//		var dragAree = $('<div id="drag_area"><div class="drag_hint">' + STRINGS.DRAG_TO_HERE + '</div></div)').addClass('normal').appendTo('#logo');
//        $('#upload_hint').empty();
//		$('<div>'+STRINGS.SELECT_YOUR_FILES+'</div>')
//			.addClass('hint')
//			.insertAfter('#upload_button');
//
//        var buttonLabels = $('<div class="button_lables"></div>').prependTo("#upload_button")
//        $('<div class="button_lable1"></div>').text(STRINGS.SELECT_BUTTON_LABLE1).appendTo(buttonLabels);
//        $('<div class="button_lable2"></div>').text(STRINGS.SELECT_BUTTON_LABLE2).appendTo(buttonLabels);
		dragUpload();
	}
	
	function showHtml4View() {
//        $('#upload_button').css('background-image', 'url("images/select_file1_rollover.jpg")');
//		  $('#upload_hint').html(STRINGS.SELECT_YOUR_FILES);
//        $('<div class="button_lable">' + STRINGS.SELECT_BUTTON_LABLE + '</div>').prependTo("#upload_button")
	}

	$(document).ready(function() {
		// events delegate
		$('#right').on('click', '.delete_btn', deleteBook);
		$('#right').on('click', '.download_btn', downloadBook);
		$('.table_file_type').on('click','.file_type_tab', switchFolder)
		currentFileIndex= $.cookie('fileindex');
        if(currentFileIndex == null||currentFileIndex == undefined){
            currentFileIndex = 0;
        }
		initPageStrings();
		fillFilesContainer();
		loadFileList();
		$(window).resize(function() {
			fillFilesContainer();
		});
		bindAjaxUpload('#newfile_0');
		
		if (typeof(Worker) !== "undefined") {
			showHtml5View();
		} else {
			showHtml4View();
		}
		
		$(document).ajaxError(function(event, request, settings){
			alert(STRINGS.CANNOT_CONNECT_SERVER);
			$('.progress_wrapper, .progress').css( { 'background':'#f00' });
		});
	});
});