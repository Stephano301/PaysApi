<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Model;

class Pays extends Model
{
    protected $fillable = [
        'nom',
        'capitale',
        'population',
        'superficie_km2',
        'continent',
    ];
}