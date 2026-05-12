<?php

use Illuminate\Support\Facades\Route;
use App\Http\Controllers\PaysController;

Route::apiResource('pays', PaysController::class);