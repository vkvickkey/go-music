package com.iven.musicplayergo

object GoConstants {

    // sorting
    const val DEFAULT_SORTING = 0
    const val ASCENDING_SORTING = 1
    const val DESCENDING_SORTING = 2
    const val TRACK_SORTING = 3
    const val TRACK_SORTING_INVERTED = 4
    const val DATE_ADDED_SORTING = 5
    const val DATE_ADDED_SORTING_INV = 6
    const val ARTIST_SORTING = 7
    const val ARTIST_SORTING_INV = 8
    const val ALBUM_SORTING = 9
    const val ALBUM_SORTING_INV = 10
    const val NUMERIC_SORTING = 11
    const val NUMERIC_SORTING_INV = 12
    const val FILENAME_SORTING = 13
    const val FILENAME_SORTING_INV = 14

    // error tags
    const val TAG_OK_DIALOG = "OK_DIALOG"
    const val TAG_CHANGELOG_DIALOG = "CHANGELOG_DIALOG"
    const val TAG_TABS_DIALOG = "TABS_DIALOG"
    const val TAG_ACCENT_DIALOG = "ACCENT_DIALOG"
    const val TAG_SLEEP_TIMER_DIALOG = "SLEEP_TIMER_DIALOG"
    const val TAG_SORTING_DIALOG = "SORTING_DIALOG"
    const val TAG_FILTER_DIALOG = "FILTER_DIALOG"
    const val TAG_DETAILS_DIALOG = "DETAILS_DIALOG"
    const val TAG_NOTIFICATION_ACTIONS_DIALOG = "NOTIFICATION_ACTIONS_DIALOG"
    const val TAG_NO_MUSIC = "NO_MUSIC"
    const val TAG_NO_MUSIC_INTENT = "NO_MUSIC_INTENT"
    const val TAG_SD_NOT_READY = "SD_NOT_READY"
    const val TAG_NO_PERMISSION = "NO_PERMISSION"

    // media player
    const val CONTINUE = "CONTINUE"
    const val REWIND = "REWIND"
    const val REPEAT_OFF = "REPEAT_OFF"
    const val PLAYING = 0
    const val RESUMED = 1
    const val PAUSED = 2

    // song visualization
    const val FN = "FN" // file name
    const val TNN = "TNN" // track number

    // notifications actions
    const val REWIND_ACTION = "REWIND_ACTION"
    const val FAST_FORWARD_ACTION = "FAST_FORWARD_ACTION"
    const val CLOSE_ACTION = "CLOSE_ACTION"
    const val REPEAT_ACTION = "REPEAT_ACTION"
    const val FAVORITE_ACTION = "FAVORITE_ACTION"
    const val PREV_ACTION = "PREV_ACTION"
    const val PLAY_PAUSE_ACTION = "PLAY_PAUSE_ACTION"
    const val NEXT_ACTION = "NEXT_ACTION"
    const val FAVORITE_POSITION_ACTION = "FAVORITE_POSITION_ACTION"

    // playback speed
    const val PLAYBACK_SPEED_ONE_ONLY = "PLAYBACK_SPEED_ONE_ONLY"
    const val PLAYBACK_SPEED_PERSIST = "PLAYBACK_SPEED_PERSIST"

    // artists sections
    const val ARTIST_VIEW = "ARTIST_VIEW"
    const val ALBUM_VIEW = "ALBUM_VIEW"
    const val FOLDER_VIEW = "FOLDER_VIEW"

    val DEFAULT_ACTIVE_FRAGMENTS = listOf(ARTIST_VIEW, ALBUM_VIEW, FOLDER_VIEW)

    // tabs
    const val SETTINGS_TAB = "SETTINGS_TAB"
    const val ARTISTS_TAB = "ARTISTS_TAB"
    const val ALBUM_TAB = "ALBUM_TAB"
    const val SONGS_TAB = "SONGS_TAB"
    const val FOLDERS_TAB = "FOLDERS_TAB"

    // fragments
    const val DETAILS_FRAGMENT_TAG = "DETAILS_FRAGMENT_TAG"
    const val RESTORE_FRAGMENT = "RESTORE_FRAGMENT"
    const val ERROR_FRAGMENT_TAG = "ERROR_FRAGMENT_TAG"

    // intents
    const val LAUNCHED_BY_TILE = "LAUNCHED_BY_TILE"

    // notifications
    const val NOTIFICATION_ID = 666
    const val NOTIFICATION_ERROR_ID = 667
    const val NOTIFICATION_INTENT_REQUEST_CODE = 665
    const val NOTIFICATION_CHANNEL_ID = "go_chan_id"
    const val NOTIFICATION_CHANNEL_ERROR_ID = "go_chan_error_id"

    // permissions
    const val PERMISSION_REQUEST_READ_EXTERNAL_STORAGE = 50

}