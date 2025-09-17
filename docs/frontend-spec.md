# Frontend Specification for AmorTutor Pets & Plants Manager

## Overview
The frontend is an Android app built with Java and Material Design 3. It will have three main sections: Pets/Plants, Calendar, and Moments.

## Screens

### 1. Pets/Plants Screen
- **Layout**: Grid of pet/plant cards
- **Card Content**: Avatar, name, next scheduled task
- **Actions**: Tap to open details, long press to edit

### 2. Calendar Screen
- **Layout**: Month view with indicators for tasks
- **Task Display**: Color-coded by pet/plant
- **Actions**: Tap a day to see details, tap + to add new task

### 3. Moments Screen
- **Layout**: Timeline of photos and notes
- **Grouping**: By date and pet/plant
- **Actions**: Tap to view full moment, swipe to share

## Components
- **PetCard**: Displays pet/plant summary
- **TaskReminder**: Shows upcoming tasks
- **MomentItem**: Displays a moment in the timeline

## Navigation
- Bottom navigation bar with 3 tabs: Pets/Plants, Calendar, Moments

## Theming
- Primary Color: Green (#4CAF50)
- Secondary Color: Orange (#FF9800)
- Font: Roboto

## Interactions
- **Task Completion**: Swipe to complete
- **Adding Moment**: FAB to capture photo or note
